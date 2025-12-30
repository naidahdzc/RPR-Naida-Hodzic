package com.example.lv092.controller;

import com.example.lv092.model.Predmet;
import com.example.lv09.model.PredmetModel;
import javafx.collections.ObservableList;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;


public class PredmetController {

    private final PredmetModel model = PredmetModel.getInstance();

    public void popuniChoiceBox(ChoiceBox<Predmet> choiceBox) {
        ObservableList<Predmet> predmeti = model.getPredmeti();
        choiceBox.setItems(predmeti);
    }

    public Predmet pronadjiPredmetPoId(TextField idField) {
        try {
            int id = Integer.parseInt(idField.getText());
            return model.dajPredmetPoId(id);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public String azurirajPredmet(Predmet p) {
        return model.azurirajPredmet(p);
    }

    public String obrisiPredmet(int id) {
        return model.obrisiPredmetPoId(id);
    }
}
