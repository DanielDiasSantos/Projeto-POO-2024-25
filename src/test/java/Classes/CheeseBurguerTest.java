package Classes;
import Classes.Burguer.CheeseBurguer;
import Enums.Ingredient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CheeseBurguerTest {

    private CheeseBurguer burger;
    private List<Ingredient> ingredients;

    @BeforeEach
    void setUp(){
        ingredients = Arrays.asList(
                Ingredient.PAO,
                Ingredient.CARNE,
                Ingredient.QUEIJO,
                Ingredient.CARNE,
                Ingredient.PAO
        );
        burger = new CheeseBurguer(ingredients);
    }

    @Test
    void testConstructor(){
        assertEquals(ingredients, burger.getItems());
    }

    @Test
    void testAdd(){
        burger.add(Ingredient.QUEIJO);
        assertEquals(ingredients, burger.getItems());
    }

    @Test
    void testRemove(){
        int count = burger.getItemCount(Ingredient.CARNE);
        burger.remove(Ingredient.CARNE);
        assertFalse(burger.getItemCount(Ingredient.CARNE) == count-1);
    }

    @Test
    void addAll(){
        int before = burger.getLayers();
        burger.addAll(Ingredient.ALFACE, Ingredient.TOMATE);
        assertEquals(before, burger.getLayers());
    }

    @Test
    void testCalories() {
        assertEquals(500, burger.getCalories());
    }

}