package com.example.lv07.view;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class OsobaView extends VBox {

    private TextField inputField;
    private Label porukaLabel;
    private Button azurirajButton;

    public OsobaView() {

        setSpacing(10);
        setPadding(new Insets(15));

        inputField = new TextField();
        inputField.setPromptText("Unesite novo ime...");

        porukaLabel = new Label();

        azurirajButton = new Button("Ažuriraj ime");

        getChildren().addAll(new Label("Novo ime:"), inputField, azurirajButton, porukaLabel);
    }

    // GETTERI
    public String getUlazniTekst() {
        return inputField.getText();
    }

    public Button getAzurirajButton() {
        return azurirajButton;
    }

    public void setPoruka(String poruka) {
        porukaLabel.setText(poruka);
    }
}
