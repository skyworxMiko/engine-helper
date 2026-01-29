package com.ilkeiapps.slik.indexhelper.bean;

import com.google.gson.annotations.SerializedName;

public class ListAppIdItem{

	@SerializedName("appId ")
	private String appId;

	@SerializedName("statusApplicant")
	private String statusApplicant;

	@SerializedName("idNumber")
	private String idNumber;

	public String getAppId(){
		return appId;
	}

	public String getStatusApplicant(){
		return statusApplicant;
	}

	public String getIdNumber(){
		return idNumber;
	}
}
