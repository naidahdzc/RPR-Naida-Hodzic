package com.example.lv08.model;

public class Predmet {
    private  String sifra;
    private String naziv;
    private int ects;

    public Predmet(String sifra, String naziv, int ects) {
        if(sifra == null || sifra.isBlank()) throw new IllegalArgumentException("Šifra je obavezna!");
        if(naziv == null || naziv.isBlank()) throw new IllegalArgumentException("Naziv je obavezan!");
        if(ects <= 0) throw new IllegalArgumentException("ECTS mora biti pozitivan broj!");
        this.sifra = sifra;
        this.naziv = naziv;
        this.ects = ects;
    }

    public String getSifra() { return sifra; }
    public String getNaziv() { return naziv; }
    public int getEcts() { return ects; }

    @Override
    public String toString() {
        return sifra + ", " + naziv + ", " + ects;
    }
}
