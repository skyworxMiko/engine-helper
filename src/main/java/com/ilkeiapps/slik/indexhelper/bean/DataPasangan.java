package com.ilkeiapps.slik.indexhelper.bean;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DataPasangan{

	@SerializedName("tglLahirPasangan")
	private String tglLahirPasangan;

	@SerializedName("noKtpPasangan")
	private String noKtpPasangan;

	@SerializedName("tempatLahirPasangan")
	private String tempatLahirPasangan;

	@SerializedName("namaPasangan")
	private String namaPasangan;

	@SerializedName("jenisKelaminPasangan")
	private String jenisKelaminPasangan;

}
