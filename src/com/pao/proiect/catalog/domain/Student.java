package com.pao.proiect.catalog.domain;

import java.util.*;
public class Student extends Persoana implements Comparable<Student> {
    private List<Nota> note = new ArrayList<>();
    private List<Absenta> absente = new ArrayList<>();
    private Grupa grupa;

    public Student(String id, String nume) {
        super(id, nume);
    }

    public void adaugaNota(Nota n) {
        note.add(n);
    }

    public void adaugaAbsenta(Absenta a) {
        absente.add(a);
    }

    public List<Nota> getNote() { return note; }
    public List<Absenta> getAbsente() { return absente; }

    public void setGrupa(Grupa grupa) {
        this.grupa = grupa;
    }

    public double calculeazaMedie() {
        if (note.isEmpty()) return 0;
        return note.stream().mapToInt(Nota::getValoare).average().orElse(0);
    }

    @Override
    public String getRol() {
        return "STUDENT";
    }

    @Override
    public String toString() {

        String grupaStr = (grupa != null) ? grupa.toString() : "fara grupa";

        StringBuilder sb = new StringBuilder();
        sb.append("ID=").append(id)
                .append(", nume=").append(nume)
                .append(", medie=").append(calculeazaMedie())
                .append(", grupa=").append(grupaStr);

        sb.append("\n  Note:");
        if (note.isEmpty()) {
            sb.append(" -");
        } else {
            for (Nota n : note) {
                sb.append("\n    ").append(n.getValoare())
                        .append(" (").append(n.getMaterie().getNume())
                        .append(", ").append(n.getEvaluare().getTip()).append(")");
            }
        }

        sb.append("\n  Absente:");
        if (absente.isEmpty()) {
            sb.append(" -");
        } else {
            for (Absenta a : absente) {
                sb.append("\n    ")
                        .append(a.getMaterie().getNume())
                        .append(" (motivata=").append(a.isMotivata()).append(")");
            }
        }

        return sb.toString();
    }

    @Override
    public int compareTo(Student o) {
        return Double.compare(o.calculeazaMedie(), this.calculeazaMedie());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student s = (Student) o;
        return id.equals(s.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}