package com.pao.proiect.catalog.domain;

public class Evaluare {
    private String tip; // test, teza, proiect

    public Evaluare(String tip) {
        this.tip = tip;
    }

    public String getTip() {
        return tip;
    }
}