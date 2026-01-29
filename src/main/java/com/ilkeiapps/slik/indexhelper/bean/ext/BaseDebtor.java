package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDateTime;
@Getter
@Setter
@FieldNameConstants
public class BaseDebtor {

    @JsonFormat(pattern = "yyyyMMddHHmmss")
    private LocalDateTime tanggalDibentuk;

    @JsonFormat(pattern = "yyyyMMddHHmmss")
    private LocalDateTime tanggalUpdate;

    private String namaDebitur;

    private String npwp;

    private String alamat;

    private String kelurahan;

    private String kecamatan;

    private String kabKota;

    private String kabKotaKet;

    private String kodePos;

    private String negara;

    private String negaraKet;

    private String pelapor;

    private String pelaporKet;
}
