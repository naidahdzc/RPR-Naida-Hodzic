package com.example.lv09.controller;

import com.example.lv09.model.Osoba;
import com.example.lv09.model.OsobaModel;
import com.example.lv09.model.Uloga;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class OsobaController {

    @FXML
    private ListView<Osoba> osobeListView;

    @FXML
    private ChoiceBox<Uloga> ulogaChoiceBox;

    @FXML
    private Button azurirajOsobuButton;

    @FXML
    private Label porukaLabel;

    private Osoba izabranaOsoba;

    private final OsobaModel model = OsobaModel.getInstance();

    @FXML
    public void initialize() {
        // Popuni ChoiceBox
        ulogaChoiceBox.getItems().addAll(Uloga.STUDENT, Uloga.NASTAVNO_OSOBLJE);

        // Popuni ListView
        ObservableList<Osoba> osobe = model.getOsobe();
        osobeListView.setItems(osobe);

        // Listener za izbor osobe iz ListView
        osobeListView.getSelectionModel().selectedItemProperty().addListener((obs, stara, novaOsoba) -> {
            if (novaOsoba != null) {
                izabranaOsoba = novaOsoba;
                ulogaChoiceBox.setValue(izabranaOsoba.getUloga());
                porukaLabel.setVisible(false);
            }
        });

        // Listener za klik dugmeta "Ažuriraj"
        azurirajOsobuButton.setOnAction(event -> azurirajOsobu());
    }

    private void azurirajOsobu() {
        if (izabranaOsoba == null) return;

        Uloga novaUloga = ulogaChoiceBox.getValue();
        if (novaUloga != izabranaOsoba.getUloga()) {
            izabranaOsoba.setUloga(novaUloga); // Promjena u ObservableList
            String msg = model.azurirajOsobu(izabranaOsoba); // Promjena u bazi
            Platform.runLater(() -> {
                porukaLabel.setText(msg);
                porukaLabel.setVisible(true);
            });
        }
    }
}
