package com.ilkeiapps.slik.indexhelper.bean;

import com.ilkeiapps.slik.indexhelper.bean.ext.IdebGeneric;
import lombok.Data;

@Data
public class ResultIdeb {

    private String idNumber;

    private String idType;

    private String statusApplicant;

    private IdebGeneric idebJson;

    private String pdf;

}
