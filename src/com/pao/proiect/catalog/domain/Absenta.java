package com.pao.proiect.catalog.domain;

public class Absenta {
    private Materie materie;
    private boolean motivata;

    public Absenta(Materie materie, boolean motivata) {
        this.materie = materie;
        this.motivata = motivata;
    }

    public Materie getMaterie() {
        return materie;
    }

    public boolean isMotivata() {
        return motivata;
    }
}