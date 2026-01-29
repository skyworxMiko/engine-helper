package com.ilkeiapps.slik.indexhelper.bean.ext;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@FieldNameConstants
public class FacilitySummary {

    private Double plafonEfektifKreditPembiayaan;

    private Double plafonEfektifLc;

    private Double plafonEfektifGyd;

    private Double plafonEfektifSec;

    private Double plafonEfektifLain;

    private Double plafonEfektifTotal;

    private Double bakiDebetKreditPembiayaan;

    private Double bakiDebetLc;

    private Double bakiDebetGyd;

    private Double bakiDebetSec;

    private Double bakiDebetLain;

    private Double bakiDebetTotal;

    private Integer krediturBankUmum;

    private Integer krediturBPRS;

    private Integer krediturLp;

    private Integer krediturLainnya;

    private String kualitasTerburuk;

    private String kualitasBulanDataTerburuk;
}
