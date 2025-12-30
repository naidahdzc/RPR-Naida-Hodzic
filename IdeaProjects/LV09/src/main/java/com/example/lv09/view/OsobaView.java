package com.example.lv09.view;

import com.example.lv09.model.Osoba;
import com.example.lv09.model.OsobaModel;
import com.example.lv09.model.Uloga;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class OsobaView extends VBox {

    private final ListView<Osoba> osobeListView = new ListView<>();
    private final ChoiceBox<Uloga> ulogaChoiceBox = new ChoiceBox<>();
    private final Button azurirajOsobuButton = new Button("Ažuriraj");
    private final Label porukaLabel = new Label("Poruka");

    private Osoba izabranaOsoba;

    private final OsobaModel model = OsobaModel.getInstance();

    public OsobaView() {
        // Postavke VBox
        setSpacing(10);
        setPadding(new Insets(10));

        // Label i ListView
        Label listaLabel = new Label("Lista osoba:");
        osobeListView.setPrefHeight(200);

        // HBox za ChoiceBox i Button
        HBox hbox = new HBox(10);
        Label ulogaLabel = new Label("Uloga:");
        hbox.getChildren().addAll(ulogaLabel, ulogaChoiceBox, azurirajOsobuButton);

        // Poruka Label
        porukaLabel.setVisible(false);
        porukaLabel.setStyle("-fx-text-fill: green;");

        // Dodavanje elemenata u VBox
        getChildren().addAll(listaLabel, osobeListView, hbox, porukaLabel);

        // Popuni ChoiceBox
        ulogaChoiceBox.getItems().addAll(Uloga.STUDENT, Uloga.NASTAVNO_OSOBLJE);

        // Popuni ListView iz modela
        ObservableList<Osoba> osobe = model.getOsobe();
        osobeListView.setItems(osobe);

        // Listener za izbor osobe
        osobeListView.getSelectionModel().selectedItemProperty().addListener((obs, stara, novaOsoba) -> {
            if (novaOsoba != null) {
                izabranaOsoba = novaOsoba;
                ulogaChoiceBox.setValue(izabranaOsoba.getUloga());
                porukaLabel.setVisible(false);
            }
        });

        // Listener za dugme "Ažuriraj"
        azurirajOsobuButton.setOnAction(event -> azurirajOsobu());
    }

    private void azurirajOsobu() {
        if (izabranaOsoba == null) return;

        Uloga novaUloga = ulogaChoiceBox.getValue();
        if (novaUloga != izabranaOsoba.getUloga()) {
            izabranaOsoba.setUloga(novaUloga);
            String msg = model.azurirajOsobu(izabranaOsoba);
            Platform.runLater(() -> {
                porukaLabel.setText(msg);
                porukaLabel.setVisible(true);
            });
        }
    }
}
