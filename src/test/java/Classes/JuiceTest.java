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
    void testFlavorAlternationPattern() {
        Juice j1 = new Juice(Flavor.LARANJA);
        Juice j2 = new Juice(Flavor.LARANJA);
        Juice j3 = new Juice(Flavor.LARANJA);
        Juice j4 = new Juice(Flavor.LARANJA);

        assertEquals("Laranja", j1.getFlavor());
        assertEquals("Laranja", j2.getFlavor());
        assertEquals("Limão", j3.getFlavor());
        assertEquals("Laranja", j4.getFlavor());
    }

    @Test
    void testGetName() {
        Juice juice = new Juice(Flavor.LARANJA);
        assertEquals("Sumo", juice.getName());
    }

    @Test
    void testToStringOutput() {
        Juice juice = new Juice(Flavor.LIMAO);
        String flavor = juice.getFlavor();  // Pode ser "Laranja" ou "Limão" dependendo da ordem
        assertEquals("Sumo de" + flavor + "natural.", juice.toString());
    }

    @Test
    void testGetVolume() {
        Juice juice = new Juice(Flavor.LARANJA);
        assertEquals(33, juice.getVolume());
    }

    @Test
    void testResetProductionCountRestartsCycle() {
        Juice j1 = new Juice(Flavor.LARANJA);
        Juice j2 = new Juice(Flavor.LARANJA);
        Juice j3 = new Juice(Flavor.LARANJA); // deve ser Limão

        assertEquals("Laranja", j1.getFlavor());
        assertEquals("Laranja", j2.getFlavor());
        assertEquals("Limão", j3.getFlavor());

        Juice.resetProductionCount();

        Juice j4 = new Juice(Flavor.LARANJA); // volta a ser Laranja
        assertEquals("Laranja", j4.getFlavor());
    }

}