package com.ilkeiapps.slik.indexhelper.bean;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.FieldNameConstants;

@Setter
@Getter
@FieldNameConstants
@ToString(includeFieldNames = true)
public class SlikResultRequest {

    private String requestid;


    private String type;

    @JsonProperty("appid ")
    private String appid;
}
