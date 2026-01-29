package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;

@Getter
@Setter
@FieldNameConstants
public class Lc extends BaseFacility {

    private String noLc;

    private String bankBeneficiary;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalAkadAwal;

    private String noAkadAwal;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalAkadAkhir;

    private String noAkadAkhir;

    private Double lcAmount;

    private Double setoraJaminan;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalWanPrestasi;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalJthTempo;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalKeluar;

    private Double plafon;

    private String tujuanLc;

    private String tujuanLcKet;

    private String jenisLc;

    private String jenisLcKet;

    private String kualitas;

    private String kualitasKet;
}
