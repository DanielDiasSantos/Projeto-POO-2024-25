package Classes;
import Classes.Burguer.ExtraBurger;
import Enums.Ingredient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ExtraBurgerTest {
    //Todos os testes tão a funcionar
    private ExtraBurger burger;

    @BeforeEach
    public void setUp() {
        burger = new ExtraBurger(Ingredient.QUEIJO);
    }

    @Test
    public void testConstructor() {
        List<Ingredient> ingredients = burger.getItems();
        assertEquals(3, ingredients.size());
        assertEquals(Ingredient.PAO, ingredients.get(0));
        assertEquals(Ingredient.QUEIJO, ingredients.get(1));
        assertEquals(Ingredient.PAO, ingredients.get(2));
    }

    @Test
    public void testIngredientsNotEmpty() {
        List<Ingredient> ingredients = burger.getItems();
        assertFalse(ingredients.isEmpty());
    }

    @Test
    public void testBread() {
        List<Ingredient> ingredients = burger.getItems();
        assertEquals(Ingredient.PAO, ingredients.get(0));
        assertEquals(Ingredient.PAO, ingredients.get(ingredients.size() - 1));
    }

}