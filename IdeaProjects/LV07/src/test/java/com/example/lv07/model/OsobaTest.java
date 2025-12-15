package com.example.lv07.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class OsobaTest {

    private OsobaModel model;

    @BeforeEach
    void setUp() {
        model = new OsobaModel();
    }

    @Test
    void dodajOsobu() {
        String rezultat = model.dodajOsobu(1, "Marko", "Markovic", "Adresa 1",
                LocalDate.of(1990, 5, 10), "1005990123456", Uloga.STUDENT);
        assertEquals("Osoba je uspjesno dodana!", rezultat);
        assertEquals(1, model.dajSveOsobe().size());

        Osoba osoba = model.dajOsobuPoId(1);
        assertNotNull(osoba);
        assertEquals("Marko", osoba.getIme());
        assertEquals("Markovic", osoba.getPrezime());
        assertEquals(Uloga.STUDENT, osoba.getUloga());
    }

    @Test
    void dajSveOsobe() {
        model.napuni();
        assertEquals(2, model.dajSveOsobe().size());
    }

    @Test
    void dajOsobuPoId() {
        model.napuni();
        Osoba osoba = model.dajOsobuPoId(1);
        assertNotNull(osoba);
        assertEquals("Neko", osoba.getIme());

        assertNull(model.dajOsobuPoId(99));
    }

    @Test
    void azurirajOsobu() {
        model.napuni();

        String rezultat = model.azurirajOsobu(1,
                "Ana", "Anic", "Nova adresa",
                LocalDate.of(2000, 1, 1), "0101000123456", Uloga.NASTAVNO_OSOBLJE);
        assertEquals("Osoba je uspjesno azurirana!", rezultat);

        Osoba osoba = model.dajOsobuPoId(1);
        assertEquals("Ana", osoba.getIme());
        assertEquals("Anic", osoba.getPrezime());
        assertEquals("Nova adresa", osoba.getAdresa());
        assertEquals(LocalDate.of(2000, 1, 1), osoba.getDatumRodjenja());
        assertEquals("0101000123456", osoba.getMaticniBroj());
        assertEquals(Uloga.NASTAVNO_OSOBLJE, osoba.getUloga());

        rezultat = model.azurirajOsobu(2, "Marko", null, null, null, null, null);
        assertEquals("Osoba je uspjesno azurirana!", rezultat);
        osoba = model.dajOsobuPoId(2);
        assertEquals("Marko", osoba.getIme());
        assertEquals("Nekic 2", osoba.getPrezime()); // ostalo nepromijenjeno

        rezultat = model.azurirajOsobu(99, "Test", null, null, null, null, null);
        assertEquals("Osoba nije pronadjena!", rezultat);
    }

    @Test
    void obrisiOsobu() {
        model.napuni();
        String rezultat = model.obrisiOsobu(1);
        assertEquals("Osoba je uspjesno obrisana", rezultat);
        assertNull(model.dajOsobuPoId(1));

        // Brisanje nepostojeće osobe
        rezultat = model.obrisiOsobu(99);
        assertEquals("Osoba nije pronadjena", rezultat);
    }

    @Test
    void napuni() {
        model.napuni();
        assertEquals(2, model.dajSveOsobe().size());

        Osoba osoba1 = model.dajOsobuPoId(1);
        Osoba osoba2 = model.dajOsobuPoId(2);

        assertEquals("Neko", osoba1.getIme());
        assertEquals(Uloga.STUDENT, osoba1.getUloga());

        assertEquals("Neko 2", osoba2.getIme());
        assertEquals(Uloga.NASTAVNO_OSOBLJE, osoba2.getUloga());
    }
}
