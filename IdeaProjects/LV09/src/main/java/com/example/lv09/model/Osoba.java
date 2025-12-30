package com.example.lv09.model;

public class Osoba {

        private int id;
        private String ime, prezime, adresa, datumRodjenja, maticniBroj, uloga;

        public Osoba(int id, String ime, String prezime, String adresa, String datumRodjenja, String maticniBroj, String uloga) {
            this.id = id;
            this.ime = ime;
            this.prezime = prezime;
            this.adresa = adresa;
            this.datumRodjenja = datumRodjenja;
            this.maticniBroj = maticniBroj;
            this.uloga = uloga;
        }

        public int getId() { return id; }
        public String getIme() { return ime; }
        public String getPrezime() { return prezime; }
        public String getAdresa() { return adresa; }
        public String getDatumRodjenja() { return datumRodjenja; }
        public String getMaticniBroj() { return maticniBroj; }
        public String getUloga() { return uloga; }

        @Override
        public String toString() {
            return ime + " " + prezime + " (" + uloga + ")";
        }

    public void setUloga(Uloga novaUloga) {
            this.uloga=novaUloga;
    }
}



