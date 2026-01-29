package com.ilkeiapps.slik.indexhelper.bean;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SlikRequestIndividu {

	@SerializedName("robotFind")
	private String robotFind;

	@SerializedName("jenisProduct")
	private String jenisProduct;

	@SerializedName("jenisIdentitas")
	private String jenisIdentitas;

	@SerializedName("noKtp")
	private String noKtp;

	@SerializedName("npwp")
	private String npwp;

	@SerializedName("passport")
	private String passport;

	@SerializedName("dataPasangan")
	private DataPasangan dataPasangan;

	@SerializedName("tujuanSlikChecking")
	private String tujuanSlikChecking;

	@SerializedName("tglLahir")
	private String tglLahir;

	@SerializedName("idUserCabang")
	private String idUserCabang;

	@SerializedName("kodeCabang")
	private String kodeCabang;

	@SerializedName("tempatLahir")
	private String tempatLahir;

	@SerializedName("jenisKelamin")
	private String jenisKelamin;

	@SerializedName("namaNasabah")
	private String namaNasabah;

	@SerializedName("channelId")
	private String channelId;

	@SerializedName("noAplikasi")
	private String noAplikasi;

	@SerializedName("flagIdentityNumberException")
	private Boolean flagIdentityNumberException;

	private String requestId;
}
