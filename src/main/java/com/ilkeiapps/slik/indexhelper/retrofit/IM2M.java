package com.ilkeiapps.slik.indexhelper.retrofit;

import com.ilkeiapps.slik.indexhelper.bean.*;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface IM2M {

    @POST("cbasws/slikrequestindividu/withrequest")
    Call<SlikResponse> individu(@Body SlikRequestIndividu src);

    @POST("cbasws/slikrequestbadanusaha/withrequest")
    Call<SlikResponse> badanUsaha(@Body SlikRequestBadanUsaha src);

    @POST("cbasws/slikresult/all")
    Call<SlikResultResponseAll> cekResult(@Body SlikResultRequest src);

}
