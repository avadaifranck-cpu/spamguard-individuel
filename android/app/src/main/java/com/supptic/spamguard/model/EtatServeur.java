package com.supptic.spamguard.model;

import com.google.gson.annotations.SerializedName;

public class EtatServeur {

    @SerializedName("statut")
    private String statut;

    public EtatServeur() {
    }

    public EtatServeur(String statut) {
        this.statut = statut;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public boolean estEnLigne() {
        return statut != null && "ok".equalsIgnoreCase(statut.trim());
    }
}