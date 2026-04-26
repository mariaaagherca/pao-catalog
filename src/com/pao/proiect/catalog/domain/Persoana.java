package com.pao.proiect.catalog.domain;

public abstract class Persoana {
    protected String id;
    protected String nume;

    public Persoana(String id, String nume) {
        this.id = id;
        this.nume = nume;
    }

    public String getId() { return id; }
    public String getNume() { return nume; }

    public abstract String getRol();
}