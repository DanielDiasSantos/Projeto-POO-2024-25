package Classes;

import Classes.Beverage.Water;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WaterTest {

    Water water;

    @BeforeEach
    void setUp(){
        water = new Water();
    }
    @Test
    void testGetName() {
        assertEquals("Água", water.getName());
    }

    @Test
    void testGetVolume() {
        assertEquals(100, water.getVolume());
    }

    @Test
    void testToString() {
        String expected = "Água é vida.100cl de natureza pura.";
        assertEquals(expected, water.toString());
    }
}