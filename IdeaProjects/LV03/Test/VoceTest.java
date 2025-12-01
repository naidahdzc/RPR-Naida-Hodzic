import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VoceTest {

    private Voce jabuka;

    @Test
    void Zdravlje() {
        assertTrue(jabuka.Zdravlje());
    }

    @BeforeEach
    void setUp() {
        jabuka = new Voce("Malus domestica", "Bosna", 0.8);
        jabuka.dodajNutritivnuVrijednost("Masti", 10);
        jabuka.dodajNutritivnuVrijednost("Ugljikohidrati", 20);
        jabuka.dodajNutritivnuVrijednost("Proteini", 5);

    }

    @Test
    void DajBrojKalorija() {
        assertEquals(35, jabuka.DajBrojKalorija());
    }

    @Test
    void testBaciIzuzetak() {
        Voce voce = new Voce("Banana", "Brazil", 1.2);

        Exception e = assertThrows(BrojKalorijaException.class,
                voce::baciIzuzetak
        );
    }

    @Test
    void ToString() {
        String result = jabuka.toString();
        assertTrue(result.contains("Malus domestica"));
        assertTrue(result.contains("Bosna"));
        assertTrue(result.contains("0.8"));
    }
}
