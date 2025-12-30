package com.example.lv09.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PredmetModel {

    private static final String DATABASE_URL = "jdbc:sqlite:baza.db";
    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL);
    }

    private ObservableList<Predmet> predmeti = FXCollections.observableArrayList();
    private static PredmetModel instance = null;

    public static PredmetModel getInstance() {
        if (instance == null) {
            instance = new PredmetModel();
        }
        return instance;
    }

    public static void removeInstance() {
        instance = null;
    }

    // Kreiranje tabele ako ne postoji
    public static void kreirajTabeluAkoNePostoji() {
        String sql = """
            CREATE TABLE IF NOT EXISTS Predmet (
                id INTEGER PRIMARY KEY,
                naziv TEXT,
                opis TEXT,
                brojSati INTEGER
            );
        """;

        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabela Predmet je kreirana ili vec postoji!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Dohvati sve predmete
    public List<Predmet> dajSvePredmete() {
        List<Predmet> lista = new ArrayList<>();
        String sql = "SELECT * FROM Predmet";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Predmet p = new Predmet(
                        rs.getInt("id"),
                        rs.getString("naziv"),
                        rs.getString("opis"),
                        rs.getInt("brojSati")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        predmeti.setAll(lista);
        return lista;
    }

    // Dohvati predmet po ID-u
    public Predmet dajPredmetPoId(int id) {
        String sql = "SELECT * FROM Predmet WHERE id = ?";
        Predmet predmet = null;

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                predmet = new Predmet(
                        rs.getInt("id"),
                        rs.getString("naziv"),
                        rs.getString("opis"),
                        rs.getInt("brojSati")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return predmet;
    }

    // Ažuriraj predmet
    public String azurirajPredmet(Predmet p) {
        String sql = "UPDATE Predmet SET naziv = ?, opis = ?, brojSati = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, p.getNaziv());
            pstmt.setString(2, p.getOpis());
            pstmt.setInt(3, p.getBrojSati());
            pstmt.setInt(4, p.getId());

            int promijenjeno = pstmt.executeUpdate();
            return promijenjeno > 0 ? "Predmet je uspjesno azuriran" : "Ne postoji predmet sa datim id-em";

        } catch (SQLException e) {
            return e.getMessage();
        }
    }

    // Obrisi predmet po ID-u
    public String obrisiPredmetPoId(int id) {
        String sql = "DELETE FROM Predmet WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int promijenjeno = pstmt.executeUpdate();
            if (promijenjeno > 0) {
                predmeti.removeIf(pr -> pr.getId() == id);
                return "Predmet je uspjesno obrisan";
            } else {
                return "Ne postoji predmet sa datim id-em";
            }

        } catch (SQLException e) {
            return e.getMessage();
        }
    }

    public ObservableList<Predmet> getPredmeti() {
        return predmeti;
    }
}
