package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@FieldNameConstants
public class Collateral {

    private String jenisAgunanKet;

    private Double nilaiAgunanMenurutLJK;

    private Double prosentaseParipasu;

    @JsonFormat(pattern = "yyyyMMddHHmmss")
    private LocalDateTime tanggalUpdate;

    private String nomorAgunan;

    private String jenisPengikatan;

    private String jenisPengikatanKet;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalPengikatan;

    private String namaPemilikAgunan;

    private String alamatAgunan;

    private String kabKotaLokasiAgunan;

    private String kabKotaLokasiAgunanKet;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalPenilaianPenilaiIndependen;

    private String peringkatAgunan;

    private String kodeLembagaPemeringkat;

    private String lembagaPemeringkat;

    private String buktiKepemilikan;

    private Double nilaiAgunanNjop;

    private Double nilaiAgunanIndep;

    private String namaPenilaiIndep;

    private String asuransi;

    private String keterangan;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tglPenilaianPelapor;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalDibentuk;

    private String jenisAgunan;
}
