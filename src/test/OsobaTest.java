package test;

import model.Osoba;
import model.Uloga;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.text.ParseException;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class OsobaTest {

    @Test
    public void testIspravnoKreiranjeOsobe() {
        Osoba osoba = new Osoba(1, "Ana", "Markovic", "Adresa 1",
                LocalDate.of(2000, 5, 15), "1505000123456", Uloga.STUDENT);

        assertEquals("Ana", osoba.getIme());
        assertEquals("Markovic", osoba.getPrezime());
        assertEquals("Adresa 1", osoba.getAdresa());
        assertEquals(LocalDate.of(2000, 5, 15), osoba.getDatumRodjenja());
        assertEquals("1505000123456", osoba.getMaticniBroj());
        assertEquals(Uloga.STUDENT, osoba.getUloga());
    }

    @Test
    public void testNeispravnoIme() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Osoba(2, "A", "Petrovic", "Adresa 2",
                    LocalDate.of(1999, 3, 10), "1003999123456", Uloga.NASTAVNO_OSOBLJE);
        });

        assertTrue(exception.getMessage().contains("Ime mora imati izmedju "));
    }

    @Test
    public void testMaticniBrojNeispravneDuzine() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Osoba(3, "Ivan", "Ivic", "Adresa 3",
                    LocalDate.of(1998, 8, 20), "20898", Uloga.STUDENT);
        });

        assertTrue(exception.getMessage().contains("Maticn broj mora imati tacno 13 karaktera"));
    }

    @Test
    public void testMaticniBrojNePodudaraDatum() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Osoba(4, "Maja", "Nikolic", "Adresa 4",
                    LocalDate.of(2001, 12, 5), "0512011123456", Uloga.STUDENT);
        });

        assertTrue(exception.getMessage().contains("Maticni broj se ne poklapa sa datumom rodjenja"));
    }

    @Test
    public void testNeispravnaPutanjaTxtDatoteke() {
        Exception exception = assertThrows(IOException.class, () -> {
            Osoba.ucitajOsobeIzTxtDatoteke("nepostojeca_datoteka.txt");
        });

        assertTrue(exception.getMessage().contains("nepostojeca_datoteka"));
    }

}
