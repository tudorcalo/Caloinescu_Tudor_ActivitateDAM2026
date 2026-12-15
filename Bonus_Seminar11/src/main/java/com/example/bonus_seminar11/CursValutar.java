package com.example.bonus_seminar11;

public class CursValutar {


    private String moneda;
    private double valoare;


    public CursValutar(String moneda, double valoare) {
        this.moneda = moneda;
        this.valoare = valoare;
    }

    public String getMoneda() {
        return moneda;
    }

    public double getValoare() {
        return valoare;
    }


    @Override
    public String toString() {
        return moneda
                + " = " + valoare + " RON";
    }



}
