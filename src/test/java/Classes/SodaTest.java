package Classes;

import Classes.Beverage.Soda;
import Enums.Flavor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SodaTest {

    @Test
    void testGetFlavorLaranja() {
        Soda soda = new Soda(Flavor.LARANJA, false);
        assertEquals("Laranja", soda.getFlavor());
    }

    @Test
    void testGetFlavorLimao() {
        Soda soda = new Soda(Flavor.LIMAO, false);
        assertEquals("Limão", soda.getFlavor());
    }

    @Test
    void testGetName() {
        Soda soda = new Soda(Flavor.LARANJA, false);
        assertEquals("Refrigerante", soda.getName());
    }

    @Test
    void testToStringDiet() {
        Soda soda = new Soda(Flavor.LIMAO, true);
        assertEquals("Refrigerante de Limão sem açúcar.", soda.toString());
    }

    @Test
    void testToStringNonDiet() {
        Soda soda = new Soda(Flavor.LARANJA, false);
        assertEquals("Refrigerante de Laranja.", soda.toString());
    }

    @Test
    void testGetVolume() {
        Soda soda = new Soda(Flavor.LARANJA, false);
        assertEquals(50, soda.getVolume());
    }
}