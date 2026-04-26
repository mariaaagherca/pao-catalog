package com.pao.proiect.catalog.service;

import com.pao.proiect.catalog.domain.*;
import com.pao.proiect.catalog.exception.*;

import java.util.*;

public class CatalogService {

    private static CatalogService instance;

    private List<Inscriere> inscrieri = new ArrayList<>();

    private CatalogService() {}

    public static CatalogService getInstance() {
        if (instance == null) {
            instance = new CatalogService();
        }
        return instance;
    }

    public void inscrie(Student s, Materie m) {

        if (s == null || m == null) {
            throw new IllegalArgumentException("Student sau materie null!");
        }

        if (m.getProfesori().isEmpty()) {
            throw new RuntimeException("Materia nu are profesor!");
        }

        boolean exista = inscrieri.stream()
                .anyMatch(i -> i.getStudent().equals(s) && i.getMaterie().equals(m));

        if (exista) {
            throw new RuntimeException("Student deja inscris la aceasta materie!");
        }

        inscrieri.add(new Inscriere(s, m));
    }

    public void adaugaNota(Student s, Materie m, int val, Evaluare ev) {

        if (s == null || m == null) {
            throw new IllegalArgumentException("Student sau materie null!");
        }

        if (ev == null) {
            throw new IllegalArgumentException("Evaluare null!");
        }

        if (m.getProfesori().isEmpty()) {
            throw new RuntimeException("Materia nu are profesor!");
        }

        boolean inscris = inscrieri.stream()
                .anyMatch(i -> i.getStudent().equals(s) && i.getMaterie().equals(m));

        if (!inscris) {
            throw new RuntimeException("Studentul nu este inscris la aceasta materie!");
        }

        if (val < 1 || val > 10) {
            throw new NotaInvalidaException("Nota invalida!");
        }

        s.adaugaNota(new Nota(val, m, ev));
    }

    public void adaugaAbsenta(Student s, Materie m, boolean motivata) {

        if (s == null || m == null) {
            throw new IllegalArgumentException("Student sau materie null!");
        }

        if (m.getProfesori().isEmpty()) {
            throw new RuntimeException("Materia nu are profesor!");
        }

        boolean inscris = inscrieri.stream()
                .anyMatch(i -> i.getStudent().equals(s) && i.getMaterie().equals(m));

        if (!inscris) {
            throw new RuntimeException("Nu poti adauga absenta: studentul nu e inscris!");
        }

        s.adaugaAbsenta(new Absenta(m, motivata));
    }
    public List<Inscriere> getInscrieri() {
        return inscrieri;
    }
}