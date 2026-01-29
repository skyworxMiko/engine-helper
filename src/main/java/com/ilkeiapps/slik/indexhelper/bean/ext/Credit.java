package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;

@Getter
@Setter
@FieldNameConstants
public class Credit extends BaseFacility {

    private String noRekening;

    private Double realisasiBulanBerjalan;

    private String sifatKreditPembiayaan;

    private String sifatKreditPembiayaanKet;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalAwalKredit;

    private String jenisKreditPembiayaan;

    private String jenisKreditPembiayaanKet;

    private String jenisPenggunaan;

    private String jenisPenggunaanKet;

    private Double plafon;

    private String kategoriDebiturKode;

    private String kategoriDebiturKet;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalJatuhTempo;

    private String sektorEkonomi;

    private String sektorEkonomiKet;

    private String akadKreditPembiayaan;

    private String akadKreditPembiayaanKet;

    private String kreditProgramPemerintah;

    private String kreditProgramPemerintahKet;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalAkadAwal;

    private String noAkadAwal;

    private Double sukuBungaImbalan;

    private String jenisSukuBungaImbalan;

    private String jenisSukuBungaImbalanKet;

    private String frekPerpjganKreditPembiayaan;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalAkadAkhir;

    private String noAkadAkhir;

    private Double denda;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalMacet;

    private String kodeSebabMacet;

    private String sebabMacetKet;

    private Double nilaiDalamMataUangAsal;

    private Double plafonAwal;

    private Double bakiDebet;

    private String jumlahHariTunggakan;

    private String frekuensiTunggakan;

    private Integer tunggakanBunga;

    private Double tunggakanPokok;

    private Double nilaiProyek;

    private String lokasiProyek;

    private String lokasiProyekKet;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalRestrukturisasiAkhir;

    private String frekuensiRestrukturisasi;

    private String kodeCaraRestrukturisasi;

    private String restrukturisasiKet;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalMulai;

    private String kualitas;

    private String kualitasKet;
}
