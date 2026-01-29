package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;

@Getter
@Setter
@FieldNameConstants
public class Security extends BaseFacility {

    @JsonProperty("amount")
    public Double nominalSb;

    @JsonProperty("accountNo")
    public String noSuratBerharga;

    @JsonProperty("securityType")
    public String jenisSuratBerharga;

    @JsonProperty("securityTypeDesc")
    public String jenisSuratBerhargaKet;

    @JsonProperty("sovereignRate")
    public String sovereignRate;

    @JsonProperty("isListed")
    public String listing;

    @JsonProperty("rating")
    public String peringkatSuratBerharga;

    @JsonProperty("securityOwnPurpose")
    public String tujuanKepemilikan;

    @JsonProperty("securityOwnPurposeDesc")
    public String tujuanKepemilikanKet;

    @JsonProperty("listingDate")
    @JsonFormat(pattern = "yyyyMMdd")
    public LocalDate tanggalTerbit;

    @JsonProperty("dueDate")
    @JsonFormat(pattern = "yyyyMMdd")
    public LocalDate tanggalJatuhTempo;

    @JsonProperty("interestRate")
    public Double sukuBungaImbalan;

    @JsonProperty("overdueDays")
    public Integer jumlahHariTunggakan;

    @JsonProperty("oriCurrencyAmount")
    public Double nilaiDalamMataUangAsal;

    @JsonProperty("marketValue")
    public Double nilaiPasar;

    @JsonProperty("buyAmount")
    public Double nilaiPerolehan;

    @JsonProperty("overdueAmount")
    public Double tunggakan;

    @JsonProperty("nonPerformingDate")
    @JsonFormat(pattern = "yyyyMMdd")
    public LocalDate tanggalMacet;

    @JsonProperty("nonPerformingReason")
    public String kodeSebabMacet;

    @JsonProperty("nonPerformingReasonDesc")
    public String sebabMacetKet;

    @JsonProperty("collectibilityType")
    public String kualitas;

    @JsonProperty("collectibilityTypeDesc")
    public String kualitasKet;
}
