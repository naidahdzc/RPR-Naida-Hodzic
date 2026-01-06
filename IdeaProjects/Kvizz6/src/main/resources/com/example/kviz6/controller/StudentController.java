package com.example.kviz6.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

public class StudentController {
    @FXML
    private TextField imeField;
    @FXML private Button unesiDugme;
    @FXML private HBox dugmeBox;
    @FXML private ListView<String> studentiListView;
    private ObservableList<String> studenti = FXCollections.observableArrayList();
    @FXML
    public void initialize() {
        studentiListView.setItems(studenti);
        unesiDugme.prefWidthProperty().bind(dugmeBox.widthProperty().multiply(0.75));

        unesiDugme.setOnAction(e -> { String ime = imeField.getText();
            if (ime != null && !ime.trim().isEmpty()) {
                studenti.add(ime);
                imeField.clear();
                imeField.requestFocus();
            }
        });
    }

}
