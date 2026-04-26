package com.pao.proiect.catalog.domain;

import java.util.ArrayList;
import java.util.List;

public class Materie {
    private String id;
    private String nume;
    private List<Profesor> profesori = new ArrayList<>();

    public Materie(String id, String nume) {
        this.id = id;
        this.nume = nume;
    }

    public String getNume() { return nume; }

    public void adaugaProfesor(Profesor profesor) {
        profesori.add(profesor);
    }

    public List<Profesor> getProfesori() {
        return profesori;
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append("Materie: ").append(nume).append(" | Profesori: ");

        if (profesori.isEmpty()) {
            sb.append("fara profesori");
        } else {
            for (Profesor p : profesori) {
                sb.append(p.getNume()).append(" ");
            }
        }

        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Materie)) return false;
        Materie m = (Materie) o;
        return nume.equals(m.nume);
    }

    @Override
    public int hashCode() {
        return nume.hashCode();
    }
}