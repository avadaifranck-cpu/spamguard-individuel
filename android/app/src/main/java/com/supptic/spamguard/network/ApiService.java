package com.supptic.spamguard.network;

import com.supptic.spamguard.model.EtatServeur;
import com.supptic.spamguard.model.RequeteAnalyse;
import com.supptic.spamguard.model.ReponseAnalyse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

    @GET("api/sante")
    Call<EtatServeur> verifierEtatServeur();

    @POST("api/analyser")
    Call<ReponseAnalyse> analyserMessage(@Body RequeteAnalyse requete);
}