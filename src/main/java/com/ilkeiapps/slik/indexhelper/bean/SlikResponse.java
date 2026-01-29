package com.ilkeiapps.slik.indexhelper.bean;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SlikResponse{

	@SerializedName("responseDesc")
	private String responseDesc;

	@SerializedName("requestId")
	private String requestId;

	@SerializedName("responseCode")
	private String responseCode;

	@SerializedName("listAppId")
	private List<ListAppIdItem> listAppId;

	public String getResponseDesc(){
		return responseDesc;
	}

	public String getRequestId(){
		return requestId;
	}

	public String getResponseCode(){
		return responseCode;
	}

	public List<ListAppIdItem> getListAppId(){
		return listAppId;
	}
}
