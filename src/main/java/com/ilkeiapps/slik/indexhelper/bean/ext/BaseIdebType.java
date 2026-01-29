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
public class BaseIdebType {

    private String nomorLaporan;

    private String posisiDataTerakhir;

    @JsonFormat(pattern = "yyyyMMddHHmmss")
    private LocalDateTime tanggalPermintaan;

    private FacilitySummary ringkasanFasilitas;

    private Facility fasilitas;
}
