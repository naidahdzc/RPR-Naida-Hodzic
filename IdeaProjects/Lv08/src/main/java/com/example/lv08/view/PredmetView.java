package com.example.lv08.view;

import com.example.lv08.model.PredmetModel;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PredmetView extends VBox {
    private TextField sifraField;
    private TextField nazivField;
    private TextField ectsField;
    private Button dodajButton;
    private Label porukaLabel;

    private PredmetModel model;

    public PredmetView(PredmetModel model) {
        this.model = model;
        initComponents();
    }

    private void initComponents() {
        sifraField = new TextField();
        nazivField = new TextField();
        ectsField = new TextField();
        dodajButton = new Button("Dodaj");
        porukaLabel = new Label();

        GridPane grid = new GridPane();
        grid.setVgap(10);
        grid.setHgap(10);
        grid.setPadding(new Insets(10));

        grid.add(new Label("Šifra:"), 0, 0);
        grid.add(sifraField, 1, 0);
        grid.add(new Label("Naziv:"), 0, 1);
        grid.add(nazivField, 1, 1);
        grid.add(new Label("ECTS:"), 0, 2);
        grid.add(ectsField, 1, 2);

        HBox buttonBox = new HBox(dodajButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        grid.add(buttonBox, 1, 3);

        this.getChildren().addAll(grid, porukaLabel);
        this.setSpacing(10);

        dodajButton.setOnAction(e -> dodajPredmet());
    }

    private void dodajPredmet() {
        String sifra = sifraField.getText();
        String naziv = nazivField.getText();
        int ects;

        try {
            ects = Integer.parseInt(ectsField.getText());
        } catch (NumberFormatException e) {
            porukaLabel.setText("ECTS mora biti broj!");
            return;
        }

        String poruka = model.dodajPredmet(sifra, naziv, ects);
        porukaLabel.setText(poruka);

        if (poruka.equals("Predmet uspješno dodat!")) {
            sifraField.clear();
            nazivField.clear();
            ectsField.clear();
        }
    }
}
