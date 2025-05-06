package Classes;
import Classes.Burguer.VeggieBurger;
import Enums.Ingredient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

//ta tudo a funcionar
class VeggieBurgerTest {
    private VeggieBurger veggieBurger;

    @BeforeEach
    public void setUp() {
        veggieBurger = new VeggieBurger(Ingredient.TOMATE, Ingredient.CEBOLA);
    }

    @Test
    public void testIngredients() {
        List<Ingredient> ingredients = veggieBurger.getItems();
        for (Ingredient ing : ingredients) {
            assertFalse(VeggieBurger.isForbidden(ing), "O ingrediente " + ing + " não devia estar no VeggieBurger.");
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
    public void testForbiddenIngredientThrowsException() {
        assertThrows(UnsupportedOperationException.class, () -> {
            new VeggieBurger(Ingredient.PEIXE);
        }, "Deveria lançar uma exceção ao tentar adicionar PEIXE.");
    }

    private boolean isForbidden(Ingredient ingredient) {
        return ingredient == Ingredient.CARNE ||
                ingredient == Ingredient.QUEIJO ||
                ingredient == Ingredient.PEIXE ||
                ingredient == Ingredient.OVO ||
                ingredient == Ingredient.KETCHUP;
    }

}