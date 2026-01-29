package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@FieldNameConstants
public class BaseFacility {

    @JsonFormat(pattern = "yyyyMMddHHmmss")
    private LocalDateTime tanggalDibentuk;

    @JsonFormat(pattern = "yyyyMMddHHmmss")
    private LocalDateTime tanggalUpdate;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalKondisi;

    private String ljk;

    private String ljkKet;

    private String cabang;

    private String cabangKet;

    private String tahunBulan;

    private String tahun;

    private String bulan;

    @JsonProperty("kodeKondisi")
    private String kodeKondisi;

    private String kondisiKet;

    private String kodeValuta;

    private String tipeKualitas;

    private String tipeKualitasKet;

    private String keterangan;

    private String mk;

    private String tahunBulan01Kol;

    private Integer tahunBulan01Ht;

    private String tahunBulan01;

    private String tahunBulan02Kol;

    private Integer tahunBulan02Ht;

    private String tahunBulan02;

    private String tahunBulan03Kol;

    private Integer tahunBulan03Ht;

    private String tahunBulan03;

    private String tahunBulan04Kol;

    private Integer tahunBulan04Ht;

    private String tahunBulan04;

    private String tahunBulan05Kol;

    private Integer tahunBulan05Ht;

    private String tahunBulan05;

    private String tahunBulan06Kol;

    private Integer tahunBulan06Ht;

    private String tahunBulan06;

    private String tahunBulan07Kol;

    private Integer tahunBulan07Ht;

    private String tahunBulan07;

    private String tahunBulan08Kol;

    private Integer tahunBulan08Ht;

    private String tahunBulan08;

    private String tahunBulan09Kol;

    private Integer tahunBulan09Ht;

    private String tahunBulan09;

    private String tahunBulan10Kol;

    private Integer tahunBulan10Ht;

    private String tahunBulan10;

    private String tahunBulan11Kol;

    private Integer tahunBulan11Ht;

    private String tahunBulan11;

    private String tahunBulan12Kol;

    private Integer tahunBulan12Ht;

    private String tahunBulan12;

    private String tahunBulan13Kol;

    private Integer tahunBulan13Ht;

    private String tahunBulan13;

    private String tahunBulan14Kol;

    private Integer tahunBulan14Ht;

    private String tahunBulan14;

    private String tahunBulan15Kol;

    private Integer tahunBulan15Ht;

    private String tahunBulan15;

    private String tahunBulan16Kol;

    private Integer tahunBulan16Ht;

    private String tahunBulan16;

    private String tahunBulan17Kol;

    private Integer tahunBulan17Ht;

    private String tahunBulan17;

    private String tahunBulan18Kol;

    private Integer tahunBulan18Ht;

    private String tahunBulan18;

    private String tahunBulan19Kol;

    private Integer tahunBulan19Ht;

    private String tahunBulan19;

    private String tahunBulan20Kol;

    private Integer tahunBulan20Ht;

    private String tahunBulan20;

    private String tahunBulan21Kol;

    private Integer tahunBulan21Ht;

    private String tahunBulan21;

    private String tahunBulan22Kol;

    private Integer tahunBulan22Ht;

    private String tahunBulan22;

    private String tahunBulan23Kol;

    private Integer tahunBulan23Ht;

    private String tahunBulan23;

    private String tahunBulan24Kol;

    private Integer tahunBulan24Ht;

    private String tahunBulan24;

    private List<Collateral> agunan = new ArrayList<>();

    private List<Guarantor> penjamin = new ArrayList<>();
}
