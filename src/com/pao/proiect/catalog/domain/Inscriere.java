package com.pao.proiect.catalog.domain;

public class Inscriere {
    private Student student;
    private Materie materie;

    public Inscriere(Student student, Materie materie) {
        this.student = student;
        this.materie = materie;
    }

    public Student getStudent() { return student; }
    public Materie getMaterie() { return materie; }
}