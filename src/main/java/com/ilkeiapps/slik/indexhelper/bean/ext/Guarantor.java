package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDateTime;

@Getter
@Setter
@FieldNameConstants
public class Guarantor {

    private String namaPenjamin;

    private String nomorIdentitas;

    @JsonFormat(pattern = "yyyyMMddHHmmss")
    private LocalDateTime tanggalUpdate;

    @JsonFormat(pattern = "yyyyMMddHHmmss")
    private LocalDateTime tanggalBuat;

    private String kodeJenisPenjamin;

    private String keteranganJenisPenjamin;

    private String alamatPenjamin;

    private String keterangan;
}
