import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MesoTest {
    private Meso piletina;
    @BeforeEach
    void setUp() {
        piletina = new Meso(Vrsta.PILETINA, "Srbija", 0.97);
        piletina.dodajNutritivnuVrijednost("Masti", 50);
        piletina.dodajNutritivnuVrijednost("Proteini", 80);
    }

    @Test
    void dajBrojKalorija() {
        assertEquals(156, piletina.DajBrojKalorija());
    }

    @Test
    void zdravlje() {
        assertTrue(piletina.Zdravlje(), "Meso bi trebalo biti zdravo");
    }

    @Test
    void testToString() {
    }
}