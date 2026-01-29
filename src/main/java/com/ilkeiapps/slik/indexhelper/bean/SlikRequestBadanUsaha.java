package com.ilkeiapps.slik.indexhelper.bean;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SlikRequestBadanUsaha{

	@SerializedName("robotFind")
	private String robotFind;

	@SerializedName("jenisProduct")
	private String jenisProduct;

	@SerializedName("jenisIdentitas")
	private String jenisIdentitas;

	@SerializedName("idUserCabang")
	private String idUserCabang;

	@SerializedName("npwp")
	private String npwp;

	@SerializedName("kodeCabang")
	private String kodeCabang;

	@SerializedName("tujuanSlikChecking")
	private String tujuanSlikChecking;

	@SerializedName("namaNasabah")
	private String namaNasabah;

	@SerializedName("tglPendirian")
	private String tglPendirian;

	@SerializedName("channelId")
	private String channelId;

	@SerializedName("noAplikasi")
	private String noAplikasi;

	@SerializedName("flagIdentityNumberException")
	private Boolean flagIdentityNumberException;

	private String requestId;

}
