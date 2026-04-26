package com.pao.proiect.catalog.service;

import com.pao.proiect.catalog.domain.Grupa;

import java.util.*;

public class GrupaService {

    private static GrupaService instance;

    private Map<String, Grupa> grupe = new HashMap<>();

    private GrupaService() {}

    public static GrupaService getInstance() {
        if (instance == null) {
            instance = new GrupaService();
        }
        return instance;
    }

    public void adauga(Grupa g) {
        if (grupe.containsKey(g.getNume())) {
            throw new RuntimeException("Grupa deja exista!");
        }
        grupe.put(g.getNume(), g);
    }

    public Grupa getByNume(String nume) {
        if (!grupe.containsKey(nume)) {
            throw new RuntimeException("Grupa nu exista!");
        }
        return grupe.get(nume);
    }

    public Collection<Grupa> getAll() {
        return grupe.values();
    }
}