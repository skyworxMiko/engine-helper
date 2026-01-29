package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.util.List;

@Getter
@Setter
@FieldNameConstants
public class Facility {

    @JsonProperty("kreditPembiayan")
    @SerializedName("kreditPembiayan")
    private List<Credit> kreditPembiayaan;

    private List<Lc> lcs;

    private List<BankGuarantee> garansiYgDiberikan;

    private List<Security> suratBerharga;

    private List<Others> fasilitasLain;

}
