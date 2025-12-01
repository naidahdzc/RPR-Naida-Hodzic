import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProdavacTest {
    private Prodavac p1;
    private  Prodavac p2;

    @BeforeEach
    void setUp() {
        p1 = new Prodavac("Amir", "Hadzic", 1, "LIC1234501");
        p2 = new Prodavac("Lejla","Kovac",2, "LIC99882");
    }

    @Test
    void ZdravljeTrue() {
        assertTrue(p1.Zdravlje(), "Prodavac bi trebao biti zdrav");
    }
    @Test
    void testZdravljeFalse() {
        assertFalse(p2.Zdravlje(), "Prodavac ne bi trebao biti zdrav");
    }

}