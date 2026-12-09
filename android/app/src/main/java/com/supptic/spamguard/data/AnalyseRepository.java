package com.supptic.spamguard.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.supptic.spamguard.model.EtatServeur;
import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.model.RequeteAnalyse;
import com.supptic.spamguard.network.ApiService;
import com.supptic.spamguard.network.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AnalyseRepository {

    private final ApiService apiService;

    public AnalyseRepository() {
        this.apiService = RetrofitClient.getApiService();
    }

    public LiveData<Resultat<ReponseAnalyse>> analyserTexte(String texte) {
        MutableLiveData<Resultat<ReponseAnalyse>> liveData = new MutableLiveData<>();
        liveData.setValue(Resultat.chargement());

        RequeteAnalyse requete = new RequeteAnalyse(texte);
        apiService.analyserMessage(requete).enqueue(new Callback<ReponseAnalyse>() {
            @Override
            public void onResponse(Call<ReponseAnalyse> call, Response<ReponseAnalyse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    liveData.postValue(Resultat.succes(response.body()));
                } else {
                    liveData.postValue(Resultat.erreur("Erreur serveur (" + response.code() + ")"));
                }
            }

            @Override
            public void onFailure(Call<ReponseAnalyse> call, Throwable t) {
                String msg = (t != null && t.getMessage() != null)
                        ? t.getMessage()
                        : "Impossible de contacter le serveur";
                liveData.postValue(Resultat.erreur(msg));
            }
        });

        return liveData;
    }

    public LiveData<Resultat<EtatServeur>> verifierEtatServeur() {
        MutableLiveData<Resultat<EtatServeur>> liveData = new MutableLiveData<>();
        liveData.setValue(Resultat.chargement());

        apiService.verifierEtatServeur().enqueue(new Callback<EtatServeur>() {
            @Override
            public void onResponse(Call<EtatServeur> call, Response<EtatServeur> response) {
                if (response.isSuccessful() && response.body() != null) {
                    liveData.postValue(Resultat.succes(response.body()));
                } else {
                    liveData.postValue(Resultat.erreur("Serveur indisponible (" + response.code() + ")"));
                }
            }

            @Override
            public void onFailure(Call<EtatServeur> call, Throwable t) {
                String msg = (t != null && t.getMessage() != null)
                        ? t.getMessage()
                        : "Serveur hors ligne";
                liveData.postValue(Resultat.erreur(msg));
            }
        });

        return liveData;
    }
}