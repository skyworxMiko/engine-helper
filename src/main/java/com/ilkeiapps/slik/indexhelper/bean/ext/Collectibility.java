package com.ilkeiapps.slik.indexhelper.bean.ext;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@FieldNameConstants
public class Collectibility {

    private String seq;

    private String month;

    //@JsonFormat(pattern = "yyyyMMddHHmmss")
    private String yearMonth;

    private String colCode;

    private String day;

}
