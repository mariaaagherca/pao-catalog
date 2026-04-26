package com.pao.proiect.catalog.domain;

import java.util.*;

public class Grupa {
    private String nume;
    private List<Student> studenti = new ArrayList<>();

    public Grupa(String nume) {
        this.nume = nume;
    }

    public void adaugaStudent(Student s) {
        studenti.add(s);
        s.setGrupa(this);
    }

    public List<Student> getStudenti() {
        return studenti;
    }

    public String getNume() {
        return nume;
    }

    @Override
    public String toString() {
        return "Grupa " + nume;
    }
}