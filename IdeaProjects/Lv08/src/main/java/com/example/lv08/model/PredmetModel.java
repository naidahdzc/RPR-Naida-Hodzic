package com.example.lv08.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PredmetModel {
    private ObservableList<Predmet> predmeti;

    public PredmetModel() {
        predmeti = FXCollections.observableArrayList();
    }

    public String dodajPredmet(String sifra, String naziv, int ects) {
        try {
            Predmet p = new Predmet(sifra, naziv, ects);
            predmeti.add(p);
            System.out.println("Trenutna lista predmeta:");
            predmeti.forEach(System.out::println);
            return "Predmet uspješno dodat!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }

    public ObservableList<Predmet> dajSvePredmete() {
        return predmeti;
    }
}
