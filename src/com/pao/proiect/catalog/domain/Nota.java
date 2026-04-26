package com.pao.proiect.catalog.domain;

public final class Nota {
    private final int valoare;
    private final Materie materie;
    private final Evaluare evaluare;

    public Nota(int valoare, Materie materie, Evaluare evaluare) {
        this.valoare = valoare;
        this.materie = materie;
        this.evaluare = evaluare;
    }

    public int getValoare() { return valoare; }
    public Materie getMaterie() { return materie; }
    public Evaluare getEvaluare() { return evaluare; }
}