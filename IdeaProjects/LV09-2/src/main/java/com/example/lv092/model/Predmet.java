package com.example.lv092.model;

public class Predmet {
    private int id;
    private String naziv;
    private String opis;
    private int brojSati;

    public Predmet(int id, String naziv, String opis, int brojSati) {
        this.id = id;
        this.naziv = naziv;
        this.opis = opis;
        this.brojSati = brojSati;
    }

    public int getId() { return id; }
    public String getNaziv() { return naziv; }
    public String getOpis() { return opis; }
    public int getBrojSati() { return brojSati; }

    public void setNaziv(String naziv) { this.naziv = naziv; }
    public void setOpis(String opis) { this.opis = opis; }
    public void setBrojSati(int brojSati) { this.brojSati = brojSati; }

    @Override
    public String toString() {
        return id + " - " + naziv;
    }
}
