package com.pao.proiect.catalog.service;

import com.pao.proiect.catalog.domain.*;
import com.pao.proiect.catalog.exception.*;

import java.util.*;

public class StudentService {

    private static StudentService instance;

    private Map<String, Student> studenti = new HashMap<>();

    private StudentService() {}

    public static StudentService getInstance() {
        if (instance == null) {
            instance = new StudentService();
        }
        return instance;
    }

    // ADD
    public void adauga(Student s) {
        if (studenti.containsKey(s.getId())) {
            throw new RuntimeException("Student deja existent!");
        }
        studenti.put(s.getId(), s);
    }

    // DELETE
    public void sterge(String id) {
        studenti.remove(id);
    }

    // GET
    public Student getById(String id) {
        if (!studenti.containsKey(id)) {
            throw new StudentNotFoundException("Student inexistent!");
        }
        return studenti.get(id);
    }

    // GET ALL
    public Collection<Student> getAll() {
        return studenti.values();
    }

    // SEARCH
    public List<Student> cautaDupaNume(String nume) {
        List<Student> rezultat = new ArrayList<>();

        for (Student s : studenti.values()) {
            if (s.getNume().toLowerCase().contains(nume.toLowerCase())) {
                rezultat.add(s);
            }
        }
        return rezultat;
    }

    // SORT (Comparable)
    public List<Student> sortatiDupaMedie() {
        List<Student> lista = new ArrayList<>(studenti.values());
        Collections.sort(lista);
        return lista;
    }

    // TOP
    public List<Student> top(int k) {
        List<Student> lista = sortatiDupaMedie();
        return lista.subList(0, Math.min(k, lista.size()));
    }
}