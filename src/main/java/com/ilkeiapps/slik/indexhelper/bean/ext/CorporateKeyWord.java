package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@FieldNameConstants
public class CorporateKeyWord {

    private String namaBadanUsaha;

    private String npwp;

    private String tempatPendirian;

    @JsonFormat(pattern = "yyyyMMddHHmmss")
    private String tanggalAktaPendirian;


}
