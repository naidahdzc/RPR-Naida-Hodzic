package com.example.lv07.controller;

import com.example.lv07.model.Osoba;
import com.example.lv07.model.OsobaModel;
import com.example.lv07.view.OsobaView;

public class OsobaController {

    private OsobaModel model;
    private OsobaView view;

    public OsobaController(OsobaModel model, OsobaView view) {
        this.model = model;
        this.view = view;

        // EVENT HANDLER – JavaFX način!
        view.getAzurirajButton().setOnAction(e -> azurirajIme(1)); // npr. id=1
    }

    public void azurirajIme(Integer id) {
        String rezultat = model.azurirajOsobu(id, view.getUlazniTekst(),
                null, null, null, null, null);

        view.setPoruka(rezultat);
    }

    public Osoba dajOsobuPoId(Integer id) {
        Osoba osoba = model.dajOsobuPoId(id);

        if (osoba == null) {
            view.setPoruka("Osoba nije pronadjena!");
        } else {
            view.setPoruka("Osoba pronađena: " + osoba.getIme() + " " + osoba.getPrezime());
        }
     return osoba;
    }
}
