package com.pao.proiect.catalog.domain;

import java.util.*;

public class Profesor extends Persoana {
    private List<Materie> materii = new ArrayList<>();

    public Profesor(String id, String nume) {
        super(id, nume);
    }

    public void adaugaMaterie(Materie m) {
        materii.add(m);
    }

    public List<Materie> getMaterii() {
        return materii;
    }

    @Override
    public String getRol() {
        return "PROFESOR";
    }
}