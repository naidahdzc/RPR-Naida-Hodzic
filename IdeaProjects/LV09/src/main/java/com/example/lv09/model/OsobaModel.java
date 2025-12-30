package com.example.lv09.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OsobaModel {

    private static OsobaModel instance = null;
    private static final String DATABASE_URL = "jdbc:sqlite:baza.db";

    private ObservableList<Osoba> osobe = FXCollections.observableArrayList();

    // Singleton konstruktor
    private OsobaModel() {
        kreirajTabeluAkoNePostoji();
        napuniInicijalnimPodacima();
    }

    public static OsobaModel getInstance() {
        if (instance == null) {
            instance = new OsobaModel();
        }
        return instance;
    }

    public static void removeInstance() {
        instance = null;
    }

    // Konekcija na bazu
    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL);
    }

    // Kreiranje tabele
    public void kreirajTabeluAkoNePostoji() {
        String sql = """
                CREATE TABLE IF NOT EXISTS Osoba (
                    id INTEGER PRIMARY KEY,
                    ime TEXT,
                    prezime TEXT,
                    adresa TEXT,
                    datumRodjenja TEXT,
                    maticniBroj TEXT,
                    uloga TEXT
                );
                """;
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Brisanje svih osoba iz baze
    public void isprazniTabeluOsoba() {
        String sql = "DELETE FROM Osoba";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        osobe.clear();
    }

    // Inicijalni podaci
    public void napuniInicijalnimPodacima() {
        if (!dajSveOsobeIzBaze().isEmpty()) return;

        dodajOsobuUBazu(new Osoba(1, "John", "Doe", "Some Address",
                LocalDate.parse("1995-01-15"), "1501995123456", Uloga.STUDENT));
        dodajOsobuUBazu(new Osoba(2, "Alice", "Alister", "Another Address",
                LocalDate.parse("1980-05-20"), "2005980444444", Uloga.NASTAVNO_OSOBLJE));
    }

    // Dodavanje osobe u ObservableList (GUI) i u bazu
    public String dodajOsobu(Integer id, String ime, String prezime, String adresa,
                             LocalDate datumRodjenja, String maticniBroj, Uloga uloga) {
        try {
            Osoba osoba = new Osoba(id, ime, prezime, adresa, datumRodjenja, maticniBroj, uloga);
            osobe.add(osoba);
            dodajOsobuUBazu(osoba);
            return "Osoba je uspjesno dodana!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }

    private void dodajOsobuUBazu(Osoba osoba) {
        String sql = "INSERT INTO Osoba (id, ime, prezime, adresa, datumRodjenja, maticniBroj, uloga) VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, osoba.getId());
            pstmt.setString(2, osoba.getIme());
            pstmt.setString(3, osoba.getPrezime());
            pstmt.setString(4, osoba.getAdresa());
            pstmt.setString(5, osoba.getDatumRodjenja().toString());
            pstmt.setString(6, osoba.getMaticniBroj());
            pstmt.setString(7, osoba.getUloga().name());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Dohvat svih osoba iz ObservableList
    public ObservableList<Osoba> getOsobe() {
        return osobe;
    }

    // Dohvat svih osoba iz baze
    public List<Osoba> dajSveOsobeIzBaze() {
        List<Osoba> lista = new ArrayList<>();
        String sql = "SELECT * FROM Osoba";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Osoba o = new Osoba(
                        rs.getInt("id"),
                        rs.getString("ime"),
                        rs.getString("prezime"),
                        rs.getString("adresa"),
                        LocalDate.parse(rs.getString("datumRodjenja")),
                        rs.getString("maticniBroj"),
                        Uloga.valueOf(rs.getString("uloga"))
                );
                lista.add(o);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return lista;
    }

    // Dohvat osobe po ID-u
    public Osoba dajOsobuPoId(Integer id) {
        String sql = "SELECT * FROM Osoba WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Osoba(
                        rs.getInt("id"),
                        rs.getString("ime"),
                        rs.getString("prezime"),
                        rs.getString("adresa"),
                        LocalDate.parse(rs.getString("datumRodjenja")),
                        rs.getString("maticniBroj"),
                        Uloga.valueOf(rs.getString("uloga"))
                );
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    // Ažuriranje osobe
    public String azurirajOsobu(Integer id, String novoIme, String novoPrezime, String novaAdresa,
                                LocalDate noviDatumRodjenja, String noviMaticniBroj, Uloga novaUloga) {
        StringBuilder upit = new StringBuilder("UPDATE Osoba SET ");
        boolean imaPromjene = false;
        List<Object> parametri = new ArrayList<>();

        // Dohvati postojeću osobu
        Osoba osoba = dajOsobuPoId(id);
        if (osoba == null) return "Ne postoji osoba sa datim id-em";

        // Provjera imena
        if (novoIme != null && novoIme.length() > 1) {
            upit.append("ime = ?, ");
            parametri.add(novoIme);
            imaPromjene = true;
        }

        // Prezime
        if (novoPrezime != null && !novoPrezime.isEmpty()) {
            upit.append("prezime = ?, ");
            parametri.add(novoPrezime);
            imaPromjene = true;
        }

        // Adresa
        if (novaAdresa != null && !novaAdresa.isEmpty()) {
            upit.append("adresa = ?, ");
            parametri.add(novaAdresa);
            imaPromjene = true;
        }

        // Datum rođenja
        if (noviDatumRodjenja != null) {
            upit.append("datumRodjenja = ?, ");
            parametri.add(noviDatumRodjenja.toString());
            imaPromjene = true;
        }

        // Matični broj - provjera da li odgovara datumu rođenja
        if (noviMaticniBroj != null && !noviMaticniBroj.isEmpty() && noviDatumRodjenja != null) {
            String dd = String.format("%02d", noviDatumRodjenja.getDayOfMonth());
            String mm = String.format("%02d", noviDatumRodjenja.getMonthValue());
            String yy = String.valueOf(noviDatumRodjenja.getYear()).substring(2); // zadnje 2 cifre
            if (noviMaticniBroj.startsWith(dd + mm + yy)) {
                upit.append("maticniBroj = ?, ");
                parametri.add(noviMaticniBroj);
                imaPromjene = true;
            }
        }

        // Uloga
        if (novaUloga != null) {
            upit.append("uloga = ?, ");
            parametri.add(novaUloga.name());
            imaPromjene = true;
        }

        if (!imaPromjene) return "Sva polja su ista ili neispravna!";

        upit.delete(upit.length() - 2, upit.length()); // ukloni posljednji zarez
        upit.append(" WHERE id = ?");
        parametri.add(id);

        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(upit.toString())) {
            for (int i = 0; i < parametri.size(); i++) {
                pstmt.setObject(i + 1, parametri.get(i));
            }
            int promijenjeno = pstmt.executeUpdate();
            return promijenjeno > 0 ? "Osoba je uspjesno azurirana" : "Ne postoji osoba sa datim id-em";
        } catch (SQLException e) {
            return e.getMessage();
        }
    }


    // Brisanje osobe
    public String obrisiOsobu(Integer id) {
        boolean obrisano = osobe.removeIf(o -> o.getId() == id);
        if (obrisano) {
            try (Connection conn = connect();
                 PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Osoba WHERE id=?")) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
            } catch (SQLException e) {
                return e.getMessage();
            }
            return "Osoba je uspjesno obrisana";
        } else return "Osoba nije pronadjena";
    }

    // Učitavanje iz TXT fajla
    public void napuniPodatkeIzTxtDatoteke(String putanja) throws IOException {
        osobe.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(putanja))) {
            String linija;
            while ((linija = reader.readLine()) != null) {
                String[] polja = linija.split(",");
                if (polja.length == 7) {
                    Osoba o = new Osoba(
                            Integer.parseInt(polja[0]),
                            polja[1],
                            polja[2],
                            polja[3],
                            LocalDate.parse(polja[4]),
                            polja[5],
                            Uloga.valueOf(polja[6].toUpperCase())
                    );
                    osobe.add(o);
                }
            }
        }
    }

    // Učitavanje iz XML fajla
    public void napuniPodatkeIzXmlDatoteke(String putanja) throws Exception {
        osobe.clear();
        File xmlFile = new File(putanja);
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.parse(xmlFile);
        NodeList listaCvorova = doc.getElementsByTagName("osoba");
        for (int i = 0; i < listaCvorova.getLength(); i++) {
            Node cvor = listaCvorova.item(i);
            if (cvor.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) cvor;
                Osoba o = new Osoba(
                        Integer.parseInt(element.getElementsByTagName("id").item(0).getTextContent()),
                        element.getElementsByTagName("ime").item(0).getTextContent(),
                        element.getElementsByTagName("prezime").item(0).getTextContent(),
                        element.getElementsByTagName("adresa").item(0).getTextContent(),
                        LocalDate.parse(element.getElementsByTagName("datumRodjenja").item(0).getTextContent()),
                        element.getElementsByTagName("maticniBroj").item(0).getTextContent(),
                        Uloga.valueOf(element.getElementsByTagName("uloga").item(0).getTextContent().toUpperCase())
                );
                osobe.add(o);
            }
        }
    }

    public String obrisiOsobuPoId(Integer id) {
        String sql = "DELETE FROM Osoba WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int promijenjeno = pstmt.executeUpdate();

            if (promijenjeno > 0) {
                osobe.removeIf(o -> o.getId() == id);
                return "Osoba je uspjesno obrisana";
            } else {
                return "Ne postoji osoba sa datim id-em";
            }

        } catch (SQLException e) {
            return e.getMessage();
        }
    }

}
