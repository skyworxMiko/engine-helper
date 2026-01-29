package com.ilkeiapps.slik.indexhelper.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ilkeiapps.slik.indexhelper.bean.AppRequest;
import com.ilkeiapps.slik.indexhelper.bean.ResultIdeb;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class SqlService {

    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper;

    private static final String TBL_REQUEST = "dbo.CBAS_Stagging_Request_TM";
    private static final String TBL_RESULT = "dbo.CBAS_Stagging_Result_TM";
    private static final String TBL_RESULT_DETAIL = "dbo.CBAS_Stagging_ResultDetail_TT";
    private static final String INSERT_INTO = "INSERT INTO ";
    private static final String UPDATE = "UPDATE ";

    private static final int MAX_BATCH_SIZE = 50;
    private static final int UNIQUE_REF_MAX_LENGTH = 50;
    private static final int UNIQUE_REF_SUFFIX_LENGTH = 4;

    public List<AppRequest> processSlikBean() {
        String sql =
                "SELECT TOP " + MAX_BATCH_SIZE + " " +
                " StaggingRequestId, RefferenceId, InsertTime, SearchingMethod, " +
                " DebiturName, GenderType, DateOfBirth, KTP, NPWP, PassportNumber, " +
                " IsIDFormatException, RequestPurpose, RequestStatus, ProcessingTime, ErrorRemarks " +
                "FROM " + TBL_REQUEST + " " +
                "WHERE RequestStatus = 'I' " +
                "ORDER BY InsertTime ASC";

        List<AppRequest> list = jdbcTemplate.query(sql, appRequestRowMapper);
        if (CollectionUtils.isEmpty(list)) {
            log.info("processSlikBean >>> no data with status I");
        } else {
            log.info("processSlikBean >>> found {} data with status I", list.size());
        }
        return list;
    }

    public List<AppRequest> fetchData() {
        String sql =
                "SELECT " +
                " StaggingRequestId, RefferenceId, InsertTime, SearchingMethod, " +
                " DebiturName, GenderType, DateOfBirth, KTP, NPWP, PassportNumber, " +
                " IsIDFormatException, RequestPurpose, RequestStatus, ProcessingTime, ErrorRemarks " +
                "FROM " + TBL_REQUEST + " " +
                "WHERE RequestStatus = 'P' " +
                "ORDER BY ProcessingTime ASC";

        List<AppRequest> list = jdbcTemplate.query(sql, appRequestRowMapper);
        if (CollectionUtils.isEmpty(list)) {
            log.info("fetchData >>> no data with status P");
        } else {
            log.info("fetchData >>> found {} data with status P", list.size());
        }
        return list;
    }

    public void markClear(String refferenceId) {
        log.info("markClear >>> ref={}", refferenceId);
        String sql =
                UPDATE + TBL_REQUEST + " " +
                "SET ErrorRemarks = NULL, ProcessingTime = GETDATE() " +
                "WHERE RefferenceId = ?";
        jdbcTemplate.update(sql, refferenceId);
    }

    public void markMarking(String refferenceId) {
        log.info("markMarking >>> ref={}", refferenceId);
        String sql =
                UPDATE + TBL_REQUEST + " " +
                "SET RequestStatus = 'P', ProcessingTime = GETDATE(), ErrorRemarks = NULL " +
                "WHERE RefferenceId = ?";
        jdbcTemplate.update(sql, refferenceId);
    }

    public void markError(String refferenceId, String message) {
        log.warn("markError >>> ref={} msg={}", refferenceId, message);
        String sql =
                UPDATE + TBL_REQUEST + " " +
                "SET RequestStatus = 'E', ErrorRemarks = ?, ProcessingTime = GETDATE() " +
                "WHERE RefferenceId = ?";
        jdbcTemplate.update(sql, message, refferenceId);
    }

    public void store(ResultIdeb ideb, AppRequest app) {
        String refId = app.getRefferenceId();
        log.info("store >>> saving detail for ref={} idType={} idNumber={}", refId, ideb.getIdType(), ideb.getIdNumber());

        String jsonText = null;
        if (ideb.getIdebJson() != null) {
            try {
                jsonText = objectMapper.writeValueAsString(ideb.getIdebJson());
            } catch (JsonProcessingException e) {
                log.warn("store >>> failed to serialize idebJson for ref={} : {}", refId, e.getMessage(), e);
            }
        }

        log.info("json -> {}", jsonText);

        String uniqueReference = buildUniqueReference(app, ideb);

        String sql =
                INSERT_INTO + TBL_RESULT_DETAIL + " " +
                " (RefferenceId, UniqueRefference, JSONText, PDFFileName, ResultStatus, ProcessingTime) " +
                "VALUES (?,?,?,?,?,GETDATE())";

        jdbcTemplate.update(sql, refId, uniqueReference, jsonText, ideb.getPdf(), "F");
    }

    public void storeNotFound(AppRequest app, String pdfFileName) {
        String refId = app.getRefferenceId();
        log.info("storeNotFound >>> ref={}", refId);

        Date now = new Date();

        String dataNotFoundFileName = hasText(pdfFileName) ? pdfFileName : null;

        // Upsert ke header result
        String updateSql =
                UPDATE + TBL_RESULT + " " +
                "SET ResultTime = ?, IsDataNotFound = 1, DataNotFoundFileName = ?, " +
                "    NumberJSONFile = 0, ResultStatus = 'F', ProcessingTime = GETDATE(), ErrorRemarks = NULL " +
                "WHERE RefferenceId = ?";

        int updated = jdbcTemplate.update(updateSql, now, dataNotFoundFileName, refId);

        if (updated == 0) {
            String insertSql =
                    INSERT_INTO + TBL_RESULT + " " +
                    " (RefferenceId, ResultTime, IsDataNotFound, DataNotFoundFileName, " +
                    "  NumberJSONFile, ResultStatus, ErrorRemarks, ProcessingTime) " +
                    "VALUES (?,?,?,?,?,?,?,GETDATE())";
            jdbcTemplate.update(insertSql, refId, now, 1, dataNotFoundFileName, 0, "F", null);
        }

        // Update status di tabel request sebagai selesai-not-found
        String reqSql =
                UPDATE + TBL_REQUEST + " " +
                "SET RequestStatus = 'F', ErrorRemarks = ?, ProcessingTime = GETDATE() " +
                "WHERE RefferenceId = ?";
        jdbcTemplate.update(reqSql, "Data SLIK tidak ditemukan", refId);
    }

    public void markNum(String refferenceId, int numJson, String idebOri) {
        log.info("markNum >>> ref={} numJson={} idebOriLength={}", refferenceId, numJson, idebOri != null ? idebOri.length() : 0);

        Date now = new Date();

        // Upsert ke tabel header result
        String updateSql =
                UPDATE + TBL_RESULT + " " +
                "SET ResultTime = ?, IsDataNotFound = 0, NumberJSONFile = ?, " +
                "    ResultStatus = 'F', ProcessingTime = GETDATE() " +
                "WHERE RefferenceId = ?";

        int updated = jdbcTemplate.update(updateSql, now, numJson, refferenceId);

        if (updated == 0) {
            String insertSql =
                    INSERT_INTO + TBL_RESULT + " " +
                    " (RefferenceId, ResultTime, IsDataNotFound, NumberJSONFile, " +
                    "  ResultStatus, ErrorRemarks, ProcessingTime) " +
                    "VALUES (?,?,?,?,?,?,GETDATE())";
            jdbcTemplate.update(insertSql, refferenceId, now, 0, numJson, "F", null);
        }

        // Tutup permintaan di tabel request
        String reqSql =
                UPDATE + TBL_REQUEST + " " +
                "SET RequestStatus = 'F', ProcessingTime = GETDATE() " +
                "WHERE RefferenceId = ?";
        jdbcTemplate.update(reqSql, refferenceId);
    }

    private final RowMapper<AppRequest> appRequestRowMapper = new RowMapper<AppRequest>() {
        @Override
        public AppRequest mapRow(ResultSet rs, int rowNum) throws SQLException {
            AppRequest a = new AppRequest();

            long id = rs.getLong("StaggingRequestId");
            if (!rs.wasNull()) {
                a.setStaggingRequestId((int) id);
            }

            a.setRefferenceId(rs.getString("RefferenceId"));

            Timestamp ins = rs.getTimestamp("InsertTime");
            if (ins != null) {
                a.setInsertTime(ins.toLocalDateTime());
            }

            int sm = rs.getInt("SearchingMethod");
            if (!rs.wasNull()) {
                a.setSearchingMethod(sm);
            }

            a.setDebiturName(rs.getString("DebiturName"));
            a.setGenderType(rs.getString("GenderType"));

            java.sql.Date dob = rs.getDate("DateOfBirth");
            if (dob != null) {
                LocalDate ld = dob.toLocalDate();
                a.setDateOfBirth(ld);
            }

            a.setKtp(rs.getString("KTP"));
            a.setNpwp(rs.getString("NPWP"));
            a.setPassportNumber(rs.getString("PassportNumber"));

            Boolean idEx = null;
            boolean b = rs.getBoolean("IsIDFormatException");
            if (!rs.wasNull()) {
                idEx = b;
            }
            a.setIdFormatException(idEx);

            a.setRequestPurpose(rs.getString("RequestPurpose"));
            a.setRequestStatus(rs.getString("RequestStatus"));

            Timestamp pt = rs.getTimestamp("ProcessingTime");
            if (pt != null) {
                a.setProcessingTime(pt.toLocalDateTime());
            }

            a.setErrorRemarks(rs.getString("ErrorRemarks"));

            return a;
        }
    };

    private String buildUniqueReference(AppRequest app, ResultIdeb ideb) {
        // 1) Jika ada PDF, pakai nama file (tanpa path & tanpa .pdf)
        String filenameBase = extractFilenameBase(ideb.getPdf());
        if (hasText(filenameBase)) {
            return filenameBase;
        }

        // 2) Ambil reference id
        String refId = app.getRefferenceId();

        // 3) Tentukan id type & number sesuai alur asli
        IdInfo idInfo = determineIdInfo(app, ideb);
        String idType = idInfo.type;
        String idNumber = idInfo.number;

        // 4) Fallback jika idNumber kosong
        if (!hasText(idNumber)) {
            idNumber = refId;
        }

        // 5) Normalisasi dan bangun base
        idType = idType != null ? idType.trim().toUpperCase(Locale.ROOT) : "";
        idNumber = idNumber != null ? idNumber.trim() : "";
        String base = idType + "_" + idNumber;

        // 6) Truncate sesuai konstanta
        int maxBaseLen = UNIQUE_REF_MAX_LENGTH - UNIQUE_REF_SUFFIX_LENGTH;
        if (base.length() > maxBaseLen) {
            base = base.substring(0, maxBaseLen);
        }

        // 7) Ambil sequence dan kembalikan final unique reference
        int nextSeq = getNextSequenceForUniqueRef(refId, base);
        String suffix = String.valueOf(nextSeq);

        return base + "-" + suffix;
    }

    private String extractFilenameBase(String pdf) {
        if (!hasText(pdf)) {
            return null;
        }

        String filename = pdf;
        int idxSlash = filename.lastIndexOf('/');
        if (idxSlash >= 0 && idxSlash < filename.length() - 1) {
            filename = filename.substring(idxSlash + 1);
        }

        String lower = filename.toLowerCase(Locale.ROOT);
        if (lower.endsWith(".pdf")) {
            filename = filename.substring(0, filename.length() - 4);
        }

        return hasText(filename) ? filename : null;
    }

    private IdInfo determineIdInfo(AppRequest app, ResultIdeb ideb) {
        if (hasText(app.getGenderType()) && "B".equalsIgnoreCase(app.getGenderType())) {
            return new IdInfo("NPWP", app.getNpwp());
        }

        if (hasText(app.getKtp())) {
            return new IdInfo("KTP", app.getKtp());
        } else if (hasText(app.getNpwp())) {
            return new IdInfo("NPWP", app.getNpwp());
        } else if (hasText(app.getPassportNumber())) {
            return new IdInfo("PASSPORT", app.getPassportNumber());
        } else {
            return new IdInfo(ideb.getIdType(), ideb.getIdNumber());
        }
    }

    private static final class IdInfo {
        final String type;
        final String number;
        IdInfo(String type, String number) {
            this.type = type;
            this.number = number;
        }
    }

    private int getNextSequenceForUniqueRef(String refferenceId, String base) {
        String likePattern = base + "%";

        String sql =
                "SELECT COUNT(*) " +
                        "FROM " + TBL_RESULT_DETAIL + " " +
                        "WHERE RefferenceId = ? " +
                        "  AND UniqueRefference LIKE ?";

        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, refferenceId, likePattern);
        if (count == null) {
            count = 0;
        }

        return count + 1;
    }

    private boolean hasText(String s) {
        return s != null && !s.trim().isEmpty();
    }

}
