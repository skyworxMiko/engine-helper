package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;


@Getter
@Setter
@FieldNameConstants
public class IndividualDebtor extends BaseDebtor {

    private String identitas;

    private String identitasKet;

    private String noIdentitas;

    private String jenisKelamin;

    private String jenisKelaminKet;

    private String tempatLahir;

    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate tanggalLahir;

    private String pekerjaan;

    private String pekerjaanKet;

    private String tempatBekerja;

    private String bidangUsaha;

    private String bidangUsahaKet;

    private String kodeGelarDebitur;

    private String statusGelarDebitur;
}
