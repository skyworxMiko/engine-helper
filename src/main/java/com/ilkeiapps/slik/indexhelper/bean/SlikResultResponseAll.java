package com.ilkeiapps.slik.indexhelper.bean;

import lombok.Data;

import java.util.List;

@Data
public class SlikResultResponseAll {
	private String slikCheckingResult;
	private String responseDesc;
	private String responseCode;
	private String idebOri;
	private List<ResultIdeb> resultIdeb;
}
