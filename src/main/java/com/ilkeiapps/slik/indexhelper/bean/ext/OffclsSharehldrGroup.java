package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDateTime;
import java.util.List;
@Getter
@Setter
@FieldNameConstants
public class OffclsSharehldrGroup {

    private String kodeLJK;

    private String namaLJK;

    private LocalDateTime tanggalUpdate;

    private List<OffclsSharehldr> pengurusPemilik;
}
