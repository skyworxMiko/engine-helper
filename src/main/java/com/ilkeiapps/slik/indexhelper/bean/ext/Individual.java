package com.ilkeiapps.slik.indexhelper.bean.ext;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.util.List;
@Getter
@Setter
@FieldNameConstants
public class Individual extends BaseIdebType {

    private IndividualKeyword parameterPencarian;

    private List<IndividualDebtor> dataPokokDebitur;
}
