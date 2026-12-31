package com.F1.app.agregator.services;

public class RezultatNiNaVoljoIzjema extends RuntimeException {

    public RezultatNiNaVoljoIzjema(String dirkaId) {
        super("Rezultat dirke " + dirkaId + " še ni uvožen.");
    }
}
