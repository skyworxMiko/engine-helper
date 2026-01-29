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
public class Others extends BaseFacility {
    @JsonProperty("accountNo")
    public String noRekening;

    @JsonProperty("facilityAmount")
    public Double nominalJumlahKwajibanIDR;

    //TODO
    @JsonProperty("facilityEndDatex")
    @JsonFormat(pattern = "yyyyMMdd")
    public LocalDate tanggalJatuhTempo;

    @JsonProperty("facilityStartDate")
    @JsonFormat(pattern = "yyyyMMdd")
    public LocalDate tanggalMulai;

    @JsonProperty("facilityEndDate")
    @JsonFormat(pattern = "yyyyMMdd")
    public LocalDate tanggalSelesai;

    @JsonProperty("facilityType")
    public String kodeJenisFasilitas;

    @JsonProperty("facilityTypeDesc")
    public String jenisFasilitasKet;

    @JsonProperty("interestRate")
    public Double sukuBungaImbalan;

    @JsonProperty("nonPerformingDate")
    @JsonFormat(pattern = "yyyyMMdd")
    public LocalDate tanggalMacet;

    @JsonProperty("nonPerformingReason")
    public String kodeSebabMacet;

    @JsonProperty("nonPerformingReasonDesc")
    public String sebabMacetDesc;

    @JsonProperty("oriCurrencyAmount")
    public Double nilaiDalamMataUangAsal;

    @JsonProperty("overdueAmount")
    public Double tunggakan;

    @JsonProperty("overdueDays")
    public String jumlahHariTunggakan;

    @JsonProperty("collectibilityType")
    public String kualitas;

    @JsonProperty("collectibilityTypeDesc")
    public String kualitasKet;
}
