package com.pao.proiect.catalog.service;

import com.pao.proiect.catalog.domain.*;
import com.pao.proiect.catalog.exception.MaterieNotFoundException;

import java.util.*;

public class MaterieService {

    private static MaterieService instance;

    private Map<String, Materie> materii = new HashMap<>();

    private MaterieService() {}

    public static MaterieService getInstance() {
        if (instance == null) {
            instance = new MaterieService();
        }
        return instance;
    }

    public void adauga(Materie m) {
        if (materii.containsKey(m.getNume())) {
            throw new RuntimeException("Materia deja exista!");
        }
        materii.put(m.getNume(), m);
    }

    public Materie getByNume(String nume) {
        if (!materii.containsKey(nume)) {
            throw new MaterieNotFoundException("Materia nu exista!");
        }
        return materii.get(nume);
    }

    public Collection<Materie> getAll() {
        return materii.values();
    }
}