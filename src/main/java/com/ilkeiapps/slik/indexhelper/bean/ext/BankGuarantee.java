package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;

@Getter
@Setter
@FieldNameConstants
public class BankGuarantee extends BaseFacility {

    private String accountNo;

    private String kodeTujuanGaransi;

    private String tujuanGaransiKet;

    private String jenisGaransi;

    private String jenisGaransiKet;

    private Double nominalBg;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalWanPrestasi;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalJatuhTempo;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalDiterbitkan;

    private Double plafon;

    private Double setoranJaminan;

    private String namaYangDijamin;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalAkadAwal;

    private String noAkadAwal;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalAkadAkhir;

    private String noAkadAkhir;

    private String kualitas;

    private String kualitasKet;
}
