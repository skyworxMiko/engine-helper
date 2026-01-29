package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDateTime;

@Getter
@Setter
@FieldNameConstants
public class Header {

    private String kodeReferensiPengguna;

    @JsonFormat(pattern = "yyyyMMddHHmmss")
    private LocalDateTime tanggalHasil;

    private String idPermintaan;

    private String idPenggunaPermintaan;

    private String dibuatOleh;

    private String kodeLJKPermintaan;

    private String kodeCabangPermintaan;

    private String kodeTujuanPermintaan;

    @JsonFormat(pattern = "yyyyMMddHHmmss")
    private LocalDateTime tanggalPermintaan;

    private Integer totalBagian;

    private Integer nomorBagian;

}
