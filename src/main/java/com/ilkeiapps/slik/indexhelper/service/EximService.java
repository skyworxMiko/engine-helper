package com.ilkeiapps.slik.indexhelper.service;

import com.ilkeiapps.ilkeitool.validator.IlKeiValidator;
import com.ilkeiapps.slik.indexhelper.bean.AppRequest;
import com.ilkeiapps.slik.indexhelper.bean.ResultIdeb;
import com.ilkeiapps.slik.indexhelper.bean.SlikRequestBadanUsaha;
import com.ilkeiapps.slik.indexhelper.bean.SlikRequestIndividu;
import com.ilkeiapps.slik.indexhelper.bean.SlikResultRequest;
import com.ilkeiapps.slik.indexhelper.bean.SlikResultResponseAll;
import com.ilkeiapps.slik.indexhelper.retrofit.M2MRetrofitService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

@Slf4j
@Service
@RequiredArgsConstructor
public class EximService {

    private final SqlService sqlService;
    private final M2MRetrofitService m2MRetrofitService;

    @Value("${index.helper.product.code}")
    private String productExisting;

    @Value("${index.helper.user.cabang.code}")
    private String userCabang;

    @Value("${index.helper.cabang.code}")
    private String cabangExisting;

    private static final DateTimeFormatter SLIK_DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final String PATTERN_NUMBER = "\\D";
    private static final String MESSAGE_NPWP_MANDATORY = " Nomor NPWP harus terdiri dari ";
    private static final String SAMPAI = " sampai ";
    private static final String DIGIT_ANGKA = " digit angka";
    private static final Integer WAKTU_EXPIRED = 120; // menit
    private static final String CHANNEL_ID = "WP";
    private static final String PENCARIAN_INT = "INT";
    private static final String PENCARIAN_COMB = "COMB";
    private static final String NPWP = "NPWP";
    private static final String KTP = "KTP";
    private static final String PASSPORT = "PASSPORT";

    private record ValidationData(
            String jenisIdentitas,
            String isCompany,
            int searchingMethod,
            boolean flagIdException,
            int minKtpLength,
            int minNpwpLength,
            int minPassportLength,
            int maxIdentityLength) {
    }

    private String formatLocalDateOrToday(LocalDate ld) {
        return Objects.requireNonNullElseGet(ld, LocalDate::now).format(SLIK_DATE_FMT);
    }

    public void run() {
        log.info("run >>> start");

        List<AppRequest> data = sqlService.processSlikBean();

        if (CollectionUtils.isEmpty(data)) {
            log.info("run >>> data is null");
            return;
        }

        for (AppRequest dto : data) {
            log.info("run >>> processing: {} --- {} --- {}", dto.getRefferenceId(), dto.getGenderType(),
                    dto.getSearchingMethod());
            processDto(dto);
        }

        log.info("run >>> done");
    }

    private void processDto(AppRequest dto) {
        var pr = IlKeiValidator.builder().withPojo(dto)
                .pick(AppRequest.Fields.genderType, "Tipe Nasabah (iscompany)").asString().isMandatory().pack()
                .pick(AppRequest.Fields.searchingMethod, "Tipe Pencarian").asString().isMandatory().pack()
                .pick(AppRequest.Fields.requestPurpose, "Tujuan SLIK (request_purpose)").asString().withMinLen(1)
                .isMandatory().pack()
                .pick(AppRequest.Fields.requestStatus, "Status").asString().isMandatory().pack()
                .pick(AppRequest.Fields.refferenceId, "Reffid").asString().isMandatory().withMinLen(1).pack()
                .validate();
        if (Boolean.FALSE.equals(pr.getResult())) {
            sqlService.markError(dto.getRefferenceId(), pr.getMessage());
            return;
        }

        String jenisIdentitas = computeJenisIdentitas(dto);

        if (isExpired(dto)) {
            sqlService.markError(dto.getRefferenceId(), " Process expired");
            return;
        }

        sqlService.markClear(dto.getRefferenceId());

        Integer searchingMethod = dto.getSearchingMethod();
        if (searchingMethod == null) {
            sqlService.markError(dto.getRefferenceId(), " Tipe Pencarian tidak boleh kosong^Manual Check");
            return;
        }
        String isCompany = dto.getGenderType() != null ? dto.getGenderType().trim() : "";

        boolean flagIdException = Boolean.TRUE.equals(dto.getIdFormatException());
        ValidationData vd = new ValidationData(
                jenisIdentitas,
                isCompany,
                searchingMethod,
                flagIdException,
                flagIdException ? 3 : 16, // minKtp
                flagIdException ? 3 : 15, // minNpwp
                flagIdException ? 3 : 7, // minPassport
                flagIdException ? 255 : 16 // maxIdentity
        );

        validateAndCallBySearchingMethod(dto, vd);
    }

    private void validateAndCallBySearchingMethod(AppRequest dto, ValidationData vd) {
        String rbotFind = (vd.searchingMethod() == 1) ? PENCARIAN_INT : PENCARIAN_COMB;
        if (vd.searchingMethod() == 1) {
            // INTERAKTIF
            boolean ok = validateInteractive(dto, vd.isCompany(), vd.minKtpLength(), vd.minNpwpLength(),
                    vd.minPassportLength(), vd.maxIdentityLength());
            if (!ok)
                return;

            callSlikService(dto, rbotFind, vd.flagIdException(), vd.jenisIdentitas(), vd.isCompany());

        } else if (vd.searchingMethod() == 2) {
            // KOMBINASI
            boolean ok = validateCombination(dto, vd.isCompany(), vd.minNpwpLength(), vd.maxIdentityLength());
            if (!ok)
                return;

            callSlikService(dto, rbotFind, vd.flagIdException(), vd.jenisIdentitas(), vd.isCompany());

        } else {
            sqlService.markError(dto.getRefferenceId(), " Tipe Pencarian tidak dikenali");
        }
    }

    private boolean isExpired(AppRequest dto) {
        String status = dto.getRequestStatus();
        if (status == null)
            return false;

        if (!("I".equalsIgnoreCase(status) || "P".equalsIgnoreCase(status)))
            return false;

        LocalDateTime baseTime = dto.getProcessingTime();
        if (baseTime == null)
            baseTime = dto.getInsertTime();
        if (baseTime == null)
            return false;

        var now = LocalDateTime.now();
        var duration = Duration.between(baseTime, now);
        boolean expired = duration.toMinutes() > WAKTU_EXPIRED;

        if (expired) {
            log.error("run >>> process expired because status {} > {} minutes, reffId={}", status, WAKTU_EXPIRED,
                    dto.getRefferenceId());
        }
        return expired;
    }

    private void callSlikService(AppRequest dto, String rbotFind, boolean flagIdException, String jenisIdentitas,
            String isCompany) {
        retrofit2.Call<?> call;
        String reff = dto.getRefferenceId();
        boolean isBadan = "B".equalsIgnoreCase(isCompany);

        if (isBadan) {
            SlikRequestBadanUsaha req = new SlikRequestBadanUsaha();
            req.setChannelId(CHANNEL_ID);
            req.setNpwp(trimToNull(dto.getNpwp()));
            req.setJenisProduct(productExisting);
            req.setKodeCabang(cabangExisting);
            req.setNamaNasabah(dto.getDebiturName());
            req.setTglPendirian(formatLocalDateOrToday(dto.getDateOfBirth()));
            req.setTujuanSlikChecking(dto.getRequestPurpose());
            req.setIdUserCabang(userCabang);
            req.setRequestId(reff);
            req.setNoAplikasi(reff);
            req.setJenisIdentitas(NPWP);
            req.setRobotFind(rbotFind);
            req.setFlagIdentityNumberException(flagIdException);

            call = m2MRetrofitService.getConsentService().badanUsaha(req);

        } else {
            SlikRequestIndividu req = new SlikRequestIndividu();
            req.setChannelId(CHANNEL_ID);
            req.setJenisIdentitas(jenisIdentitas);
            req.setNoKtp(trimToNull(dto.getKtp()));
            req.setNpwp(trimToNull(dto.getNpwp()));
            req.setPassport(trimToNull(dto.getPassportNumber()));
            req.setJenisProduct(productExisting);
            req.setKodeCabang(cabangExisting);
            req.setNamaNasabah(dto.getDebiturName());
            req.setNoAplikasi(reff);
            req.setTglLahir(formatLocalDateOrToday(dto.getDateOfBirth()));
            req.setTujuanSlikChecking(dto.getRequestPurpose());
            req.setRobotFind(rbotFind);
            req.setFlagIdentityNumberException(flagIdException);
            req.setJenisKelamin(trimToNull(dto.getGenderType()) != null ? dto.getGenderType().trim() : "B");
            req.setIdUserCabang(userCabang);
            req.setRequestId(reff);

            call = m2MRetrofitService.getConsentService().individu(req);
        }

        try {
            var res = call.execute();
            if (res.isSuccessful() && res.body() != null) {
                ResponseInfo info = extractResponseInfo(res.body());
                if ("1".equals(info.code())) {
                    sqlService.markMarking(reff);
                } else {
                    sqlService.markError(reff, info.message());
                }

            } else {
                sqlService.markError(reff,
                        isBadan ? " Gagal memanggil service badanUsaha" : " Gagal memanggil service individu");
            }

        } catch (IOException e) {
            log.warn("run >>> error {} I, reffId={}, err={}", isBadan ? "badanUsaha" : "individu", reff, e.getMessage(),
                    e);
            sqlService.markError(reff, e.getMessage());
        }
    }

    private record ResponseInfo(String code, String message) {
    }

    private ResponseInfo extractResponseInfo(Object bodyObj) {
        try {
            var cls = bodyObj.getClass();
            var mCode = cls.getMethod("getResponseCode");
            var mDesc = cls.getMethod("getResponseDesc");

            String code = (String) mCode.invoke(bodyObj);
            String desc = (String) mDesc.invoke(bodyObj);

            return new ResponseInfo(code, desc);
        } catch (Exception e) {
            return new ResponseInfo(null, null);
        }
    }

    private String computeJenisIdentitas(AppRequest dto) {
        if (dto.getKtp() != null && !dto.getKtp().trim().isEmpty()) {
            return KTP;
        } else if (dto.getPassportNumber() != null && !dto.getPassportNumber().trim().isEmpty()) {
            return PASSPORT;
        } else {
            return NPWP;
        }
    }

    private boolean validateInteractive(AppRequest dto, String isCompany, int minKtpLength, int minNpwpLength,
            int minPassportLength, int maxIdentityLength) {
        // ===== BADAN USAHA =====
        if ("B".equalsIgnoreCase(isCompany)) {
            var pr = IlKeiValidator.builder().withPojo(dto)
                    .pick(AppRequest.Fields.npwp, " NPWP Nasabah").isMandatory().asString().withMinLen(minNpwpLength)
                    .pack().validate();
            if (Boolean.FALSE.equals(pr.getResult())) {
                sqlService.markError(dto.getRefferenceId(), pr.getMessage());
                return false;
            }

            String npwp = dto.getNpwp() == null ? "" : dto.getNpwp().replaceAll(PATTERN_NUMBER, "");
            boolean valid = npwp.length() >= minNpwpLength && npwp.length() <= maxIdentityLength;

            if (!valid) {
                sqlService.markError(dto.getRefferenceId(),
                        MESSAGE_NPWP_MANDATORY + minNpwpLength + SAMPAI + maxIdentityLength + DIGIT_ANGKA);
            }
            return valid;
        }

        // ===== INDIVIDU =====
        String ktp = dto.getKtp();
        String npwp = dto.getNpwp();
        String pass = dto.getPassportNumber();

        boolean[] flags = { hasText(ktp), hasText(npwp), hasText(pass) };
        if (!(flags[0] || flags[1] || flags[2])) {
            sqlService.markError(dto.getRefferenceId(),
                    " Salah satu identitas (KTP / NPWP / PASSPORT) harus diisi^Manual Check");
            return false;
        }

        // Pilih mode validasi secara numerik (1=KTP,2=NPWP,3=PASSPORT)
        int mode = IntStream.range(0, flags.length).filter(i -> flags[i]).findFirst().orElse(0) + 1;
        Runnable[] validators = new Runnable[] {
                () -> {
                },
                () -> validateKtp(dto, minKtpLength, maxIdentityLength),
                () -> validateNpwp(dto, minNpwpLength, maxIdentityLength),
                () -> validatePassport(dto, minPassportLength, maxIdentityLength)
        };

        validators[mode].run();

        return true;
    }

    private void validateKtp(AppRequest dto, int min, int max) {
        var pr = IlKeiValidator.builder().withPojo(dto)
                .pick(AppRequest.Fields.ktp, "KTP Nasabah").isMandatory().asString().withMinLen(min).withMaxLen(max)
                .pack().validate();
        if (Boolean.FALSE.equals(pr.getResult())) {
            sqlService.markError(dto.getRefferenceId(), pr.getMessage());
        }
    }

    private void validateNpwp(AppRequest dto, int min, int max) {
        String npwpNumeric = dto.getNpwp().replaceAll(PATTERN_NUMBER, "");
        if (npwpNumeric.length() < min || npwpNumeric.length() > max) {
            sqlService.markError(dto.getRefferenceId(), MESSAGE_NPWP_MANDATORY + min + SAMPAI + max + DIGIT_ANGKA);
        }
    }

    private void validatePassport(AppRequest dto, int min, int max) {
        var pr = IlKeiValidator.builder().withPojo(dto)
                .pick(AppRequest.Fields.passportNumber, "Passport Nasabah").isMandatory().asString().withMinLen(min)
                .withMaxLen(max).pack().validate();
        if (Boolean.FALSE.equals(pr.getResult())) {
            sqlService.markError(dto.getRefferenceId(), pr.getMessage());
        }
    }

    private boolean validateCombination(AppRequest dto, String isCompany, int minNpwpLength, int maxIdentityLength) {
        if (!"B".equalsIgnoreCase(isCompany)) {
            var pr = IlKeiValidator.builder().withPojo(dto)
                    .pick(AppRequest.Fields.debiturName, "Nama Nasabah").isMandatory().asString().withMinLen(1).pack()
                    .pick(AppRequest.Fields.genderType, " Jenis Kelamin Nasabah").isMandatory().asString().withMinLen(1)
                    .pack()
                    .pick(AppRequest.Fields.dateOfBirth, " Tanggal Lahir Nasabah").isMandatory().asString()
                    .withMinLen(8).pack()
                    .validate();
            if (Boolean.FALSE.equals(pr.getResult())) {
                sqlService.markError(dto.getRefferenceId(), pr.getMessage());
                return false;
            }
        } else {
            var pr = IlKeiValidator.builder().withPojo(dto)
                    .pick(AppRequest.Fields.debiturName, "Nama Badan Usaha").isMandatory().asString().withMinLen(1)
                    .pack()
                    .validate();
            if (Boolean.FALSE.equals(pr.getResult())) {
                sqlService.markError(dto.getRefferenceId(), pr.getMessage());
                return false;
            }
        }

        if (dto.getNpwp() != null && !dto.getNpwp().trim().isEmpty()) {
            String npwpNumeric = dto.getNpwp().replaceAll(PATTERN_NUMBER, "");
            if (npwpNumeric.length() < minNpwpLength || npwpNumeric.length() > maxIdentityLength) {
                sqlService.markError(dto.getRefferenceId(),
                        MESSAGE_NPWP_MANDATORY + minNpwpLength + SAMPAI + maxIdentityLength + DIGIT_ANGKA);
                return false;
            }
        }
        return true;
    }

    public void runCheck() {
        log.info("runCheck >>> start");

        List<AppRequest> pend = sqlService.fetchData();
        if (!CollectionUtils.isEmpty(pend)) {
            for (AppRequest r : pend) {
                log.info("runCheck >>> processing: {}", r.getRefferenceId());
                processPendingRequest(r);
            }
        }

        log.info("runCheck >>> done");
    }

    private void processPendingRequest(AppRequest r) {
        if (isExpired(r)) {
            sqlService.markError(r.getRefferenceId(), " Process expired");
            return;
        }

        SlikResultRequest pay = new SlikResultRequest();
        pay.setRequestid(r.getRefferenceId());

        try {
            var res = m2MRetrofitService.getConsentService().cekResult(pay).execute();
            var body = (res.isSuccessful() ? res.body() : null);
            if (body == null)
                return;

            log.info("runCheck >>> reffid={} responseCode={} desc={}", r.getRefferenceId(), body.getResponseCode(),
                    body.getResponseDesc());
            if ("1".equals(body.getResponseCode())) {
                handleSuccessResponse(r, body);
            } else {
                handleErrorResponse(r, body);
            }

        } catch (IOException e) {
            log.error("runCheck >>> IOException while processing reffid {}: {}", r.getRefferenceId(), e.getMessage(),
                    e);
        }
    }

    private void handleSuccessResponse(AppRequest r, SlikResultResponseAll body) {
        String sres = body.getSlikCheckingResult();
        log.info("runCheck >>> slikCheckingResult: {}", sres);
        if ("NOT FOUND".equalsIgnoreCase(sres)) {
            handleNotFoundResult(r, body);
        } else {
            handleFoundResult(r, body);
        }
    }

    private void handleNotFoundResult(AppRequest r, SlikResultResponseAll body) {
        String notFoundPdf = null;
        var idebs = body.getResultIdeb();
        if (!CollectionUtils.isEmpty(idebs)) {
            log.info("runCheck >>> not found, pdf count: {}", idebs.size());
            for (ResultIdeb ideb : idebs) {
                if (ideb == null || !hasText(ideb.getPdf())) {
                    continue;
                }
                if (notFoundPdf == null) {
                    notFoundPdf = ideb.getPdf();
                }
                sqlService.store(ideb, r);
            }
        }

        sqlService.storeNotFound(r, notFoundPdf);
    }

    private void handleFoundResult(AppRequest r, SlikResultResponseAll body) {
        var idebs = body.getResultIdeb();
        if (!CollectionUtils.isEmpty(idebs)) {
            log.info("runCheck >>> found, num of data: {}", idebs.size());
            for (ResultIdeb ideb : idebs) {
                sqlService.store(ideb, r);
            }

            sqlService.markNum(r.getRefferenceId(), idebs.size(), body.getIdebOri());
            return;
        }

        sqlService.markError(r.getRefferenceId(), body.getResponseCode());
    }

    private void handleErrorResponse(AppRequest r, SlikResultResponseAll body) {
        String desc = body.getResponseDesc();
        if ("request id not found".equalsIgnoreCase(desc) || "process rejected".equalsIgnoreCase(desc)) {
            sqlService.markError(r.getRefferenceId(),
                    "process rejected".equalsIgnoreCase(desc) ? "process already expired" : desc);
        }
    }

    private boolean hasText(String s) {
        return s != null && !s.trim().isEmpty();
    }

    private String trimToNull(String s) {
        if (s == null)
            return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}
