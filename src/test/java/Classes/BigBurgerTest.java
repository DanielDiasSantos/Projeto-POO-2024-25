package Classes;
import Classes.Burguer.BigBurger;
import Enums.Ingredient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BigBurgerTest {

    //---------------------------------------Todos bem-------------------------------------

    private BigBurger bigBurger;

    @BeforeEach
    void setUp() {
        bigBurger = new BigBurger();
    }

    @Test
    void testConstructor(){
        List<Ingredient> layers = bigBurger.getItems();
        assertEquals(3, layers.size());
        assertEquals(Ingredient.PAO, layers.get(0));
        assertEquals(Ingredient.CARNE, layers.get(1));
        assertEquals(Ingredient.PAO, layers.get(2));
    }

    @Test
    void testExtraIngredients() {
        bigBurger.addAll(Ingredient.OVO, Ingredient.KETCHUP);
        List<Ingredient> ingredients = bigBurger.getItems();
        assertTrue(ingredients.contains(Ingredient.OVO));
        assertTrue(ingredients.contains(Ingredient.KETCHUP));
        for (int i = 0; i < ingredients.size() - 1; i++) {
            assertNotEquals(ingredients.get(i), ingredients.get(i + 1));
        }
    }

    @Test
    void testCaloriesCalculation() {
        int expectedCalories = bigBurger.getLayers() * 100;
        assertEquals(expectedCalories, bigBurger.getCalories());
    }

    @Test
    void testMirrorStructure() {
        List<Ingredient> ingredients = bigBurger.getItems();
        bigBurger.add(Ingredient.QUEIJO);
        int size = ingredients.size();
        for (int i = 0; i < size / 2; i++) {
            assertEquals(ingredients.get(i), ingredients.get(size - 1 - i));
        }
    }

    @Test
    void testMiddleIngredientIsUnique() {
        List<Ingredient> ingredients = bigBurger.getItems();
        Ingredient middle = ingredients.get(ingredients.size() / 2);
        long count = ingredients.stream().filter(i -> i == middle).count();
        assertEquals(1, count);
    }
}