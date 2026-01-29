package com.ilkeiapps.slik.indexhelper.bean.ext;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.util.List;
@Getter
@Setter
@FieldNameConstants
public class Corporate extends BaseIdebType {

    private CorporateKeyWord parameterPencarian;

    private List<CorporateDebtor> dataPokokDebitur;

    private List<OffclsSharehldrGroup> kelompokPengurusPemilik;
}
