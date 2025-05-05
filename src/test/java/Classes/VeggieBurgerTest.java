package Classes;
import Classes.Burguer.VeggieBurger;
import Enums.Ingredient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class VeggieBurgerTest {
    private VeggieBurger veggieBurger;

    @BeforeEach
    public void setUp() {
        veggieBurger = new VeggieBurger(Ingredient.ALFACE, Ingredient.TOFU, Ingredient.TOMATE);
    }

    @Test
    public void testIngredients() {
        List<Ingredient> ingredients = veggieBurger.getItems();
        for (Ingredient ing : ingredients) {
            assertFalse(isForbidden(ing));
        }
    }

    @Test
    public void testBread() {
        List<Ingredient> ingredients = veggieBurger.getItems();
        assertEquals(Ingredient.PAO, ingredients.get(0));
        assertEquals(Ingredient.PAO, ingredients.get(ingredients.size() - 1));
        assertTrue(ingredients.contains(Ingredient.TOFU));
    }

    @Test
    public void testForbiddenIngredientNotIncluded() {
        VeggieBurger veggieBurger2 = new VeggieBurger(Ingredient.PEIXE, Ingredient.ALFACE, Ingredient.TOMATE);
        List<Ingredient> ingredients = veggieBurger2.getItems();
        assertFalse(ingredients.contains(Ingredient.PEIXE));
        assertTrue(ingredients.contains(Ingredient.ALFACE));
    }

    private boolean isForbidden(Ingredient ingredient) {
        return ingredient == Ingredient.CARNE ||
                ingredient == Ingredient.QUEIJO ||
                ingredient == Ingredient.PEIXE ||
                ingredient == Ingredient.OVO ||
                ingredient == Ingredient.KETCHUP;
    }

}