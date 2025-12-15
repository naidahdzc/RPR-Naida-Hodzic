package com.example.lv07.model;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class OsobaModelTest {

    private OsobaModel model;

    @BeforeEach
    void setUp() {
        model = new OsobaModel();
    }

    @Test
    public void testNapuni() {
        model.napuni();
        assertEquals(2, model.dajSveOsobe().size());

        Osoba osoba1 = model.dajSveOsobe().get(0);
        assertEquals("Neko", osoba1.getIme());
        assertEquals(Uloga.STUDENT, osoba1.getUloga());

        Osoba osoba2 = model.dajSveOsobe().get(1);
        assertEquals("Neko 2", osoba2.getIme());
        assertEquals(Uloga.NASTAVNO_OSOBLJE, osoba2.getUloga());
    }

    @Test
    public void testAzurirajOsobu_IdPostoji_SviPodaci() {
        model.napuni();
        String rezultat = model.azurirajOsobu(1,
                "Marko",
                "Markovic",
                "Nova adresa",
                LocalDate.of(2000, 1, 1),
                "0101000123456",
                Uloga.NASTAVNO_OSOBLJE);

        assertEquals("Osoba je uspjesno azurirana!", rezultat);

        Osoba osoba = model.dajOsobuPoId(1);
        assertEquals("Marko", osoba.getIme());
        assertEquals("Markovic", osoba.getPrezime());
        assertEquals("Nova adresa", osoba.getAdresa());
        assertEquals(LocalDate.of(2000, 1, 1), osoba.getDatumRodjenja());
        assertEquals("0101000123456", osoba.getMaticniBroj());
        assertEquals(Uloga.NASTAVNO_OSOBLJE, osoba.getUloga());
    }

    @Test
    public void testAzurirajOsobu_IdNePostoji() {
        model.napuni();
        String rezultat = model.azurirajOsobu(99,
                "Marko",
                "Markovic",
                "Nova adresa",
                LocalDate.of(2000, 1, 1),
                "0101000123456",
                Uloga.NASTAVNO_OSOBLJE);

        assertEquals("Osoba nije pronadjena!", rezultat);
    }

    @Test
    public void testAzurirajOsobu_SamoNekaPolja() {
        model.napuni();
        String rezultat = model.azurirajOsobu(2,
                "Ana",
                null,
                "Druga adresa",
                null,
                null,
                null);

        assertEquals("Osoba je uspjesno azurirana!", rezultat);

        Osoba osoba = model.dajOsobuPoId(2);
        assertEquals("Ana", osoba.getIme());
        assertEquals("Nekic 2", osoba.getPrezime()); // ostaje isto
        assertEquals("Druga adresa", osoba.getAdresa());
        assertEquals(LocalDate.of(1997, 9, 25), osoba.getDatumRodjenja()); // ostaje isto
        assertEquals("2509997123456", osoba.getMaticniBroj()); // ostaje isto
        assertEquals(Uloga.NASTAVNO_OSOBLJE, osoba.getUloga()); // ostaje isto
    }
}
