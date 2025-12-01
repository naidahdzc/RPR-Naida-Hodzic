import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PovrceTest {
    private Povrce mrkva;

    @BeforeEach
    void setUp() {
        mrkva = new Povrce("Daucus carota", "Hrvatska", 0.6);
        mrkva.dodajNutritivnuVrijednost("Masti", 10);
        mrkva.dodajNutritivnuVrijednost("Ugljikohidrati", 40);
        mrkva.dodajNutritivnuVrijednost("Proteini", 20);
    }

    @Test
    void zdravlje()
    {
        assertTrue(mrkva.Zdravlje(), "Povrće bi trebalo biti zdravo");
    }

    @Test
    void DajBrojKalorija() {
        assertEquals(70, mrkva.DajBrojKalorija());
    }
}