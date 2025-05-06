package Classes;

import Classes.Beverage.Juice;
import Enums.Flavor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JuiceTest {
    @BeforeEach
    void resetBeforeEachTest() {
        Juice.resetProductionCount();
    }

    @Test
    void testNameAndVolume() {
        Juice j = new Juice();
        assertEquals("Sumo", j.getName(), "getName deve devolver 'Sumo'");
        assertEquals(33, j.getVolume(), "Volume deve ser 33cl");
    }

    @Test
    void testFlavorSequence() {

        Juice j1 = new Juice();
        Juice j2 = new Juice();
        assertEquals("Laranja", j1.getFlavor());
        assertEquals("Laranja", j2.getFlavor());

        Juice j3 = new Juice();
        assertEquals("Limão", j3.getFlavor());

        Juice j4 = new Juice();
        Juice j5 = new Juice();
        assertEquals("Laranja", j4.getFlavor());
        assertEquals("Laranja", j5.getFlavor());

        Juice j6 = new Juice();
        assertEquals("Limão", j6.getFlavor());
    }


    @Test
    void testToStringContainsFlavor() {
        Juice j = new Juice();
        String s = j.toString();
        assertTrue(s.contains("Sumo de Laranja"),
                "toString deve conter 'Sumo de Laranja'");
        assertTrue(s.endsWith("natural."),
                "toString deve terminar em 'natural.'");
    }

    @Test
    void testResetProductionCount() {
        new Juice();
        new Juice();
        new Juice();
        // Reset e deve começar em Laranja de novo
        Juice.resetProductionCount();
        Juice j = new Juice();
        assertEquals("Laranja", j.getFlavor(),
                "Após reset, 1ª produção deve ser Laranja");
    }

}