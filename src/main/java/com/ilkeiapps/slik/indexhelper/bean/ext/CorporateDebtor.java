package com.ilkeiapps.slik.indexhelper.bean.ext;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;

@Getter
@Setter
@FieldNameConstants
public class CorporateDebtor extends BaseDebtor {

    private String namaLengkap;

    private String bentukBu;

    private String bentukBuKet;

    private String goPublicFlag;

    private String goprivate;

    private String tempatPendirian;

    private String noAktaPendirian;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tglAktaPendirian;

    private String noAktaTerakhir;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tglAktaTerakhir;

    private String sektorEkonomi;

    private String sektorEkonomiKet;

    private String pemeringkat;

    private String pemeringkatKet;

    private String peringkat;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalPemeringkatan;

}
