package com.example.lv07.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Osoba {

    private IntegerProperty id;
    private StringProperty ime, prezime, adresa;
    private ObjectProperty<LocalDate> datumRodjenja;
    private StringProperty maticniBroj;
    private ObjectProperty<Uloga> uloga;

    public Osoba(Integer id, String ime, String prezime, String adresa,
                 LocalDate datumRodjenja, String maticniBroj, Uloga uloga) {

        this.id = new SimpleIntegerProperty(id);
        this.ime = new SimpleStringProperty();
        this.prezime = new SimpleStringProperty();
        this.adresa = new SimpleStringProperty();
        this.datumRodjenja = new SimpleObjectProperty<>(datumRodjenja);
        this.maticniBroj = new SimpleStringProperty();
        this.uloga = new SimpleObjectProperty<>(uloga);

        // validacija
        setIme(ime);
        setPrezime(prezime);
        setAdresa(adresa);
        setMaticniBroj(maticniBroj);
    }

    public String toString() {
        return id +", "+ ime+ " , " + prezime+" ," + adresa+ " , " + maticniBroj;
    }
    public int getId() {
        return id.get();
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public String getIme() {
        return ime.get();
    }

    public void setIme(String ime) {
        if (ime == null || ime.length() < 2 || ime.length() > 50)
            throw new IllegalArgumentException("Ime mora imati izmedju 2 i 50 znakova");

        this.ime.set(ime);
    }

    public String getPrezime() {
        return prezime.get();
    }

    public void setPrezime(String prezime) {
        this.prezime.set(prezime);
    }

    public String getAdresa() {
        return adresa.get();
    }

    public void setAdresa(String adresa) {
        this.adresa.set(adresa);
    }

    public LocalDate getDatumRodjenja() {
        return datumRodjenja.get();
    }

    public void setDatumRodjenja(LocalDate datum) {
        this.datumRodjenja.set(datum);
    }

    public String getMaticniBroj() {
        return maticniBroj.get();
    }

    public void setMaticniBroj(String maticniBroj) {
        if (maticniBroj == null || maticniBroj.length() != 13)
            throw new IllegalArgumentException("Maticni broj mora imati 13 cifara");

        if (!ProvjeriMaticniBroj(maticniBroj))
            throw new IllegalArgumentException("Maticni broj se ne poklapa sa datumom rodjenja!");

        this.maticniBroj.set(maticniBroj);
    }

    public Uloga getUloga() {
        return uloga.get();
    }

    public void setUloga(Uloga uloga) {
        this.uloga.set(uloga);
    }

    public boolean ProvjeriMaticniBroj(String maticniBroj) {
        if (datumRodjenja.getValue() == null || maticniBroj == null || maticniBroj.length() < 7)
            return false;

        LocalDate datum = datumRodjenja.getValue();

        boolean danIsti = datum.getDayOfMonth() ==
                Integer.parseInt(maticniBroj.substring(0, 2));

        boolean mjesecIsti = datum.getMonthValue() ==
                Integer.parseInt(maticniBroj.substring(2, 4));

        boolean godinaIsta = (datum.getYear() % 1000) ==
                Integer.parseInt(maticniBroj.substring(4, 7));

        return danIsti && mjesecIsti && godinaIsta;
    }
}
