package Classes;
import Classes.Burguer.SimpleBurger;
import Enums.Ingredient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SimpleBurgerTest{
    //Todos os testes tao a funcionar

    private SimpleBurger burger;
    private List<Ingredient> ingredients;

    @BeforeEach
    void setUp(){
        burger = new SimpleBurger();
        ingredients = burger.getItems();
    }

    @Test
    void testConstructor(){
        assertEquals(ingredients, burger.getItems());
    }

    @Test
    void testAdd(){
        assertThrows(UnsupportedOperationException.class, () -> {
            burger.add(Ingredient.QUEIJO);
        });
        assertEquals(ingredients, burger.getItems());
    }

    @Test
    void testRemove(){
        assertThrows(UnsupportedOperationException.class, () -> {
            burger.remove(Ingredient.QUEIJO);
        });
        assertEquals(ingredients, burger.getItems());

    }

    @Test
    void testCalories() {
        assertEquals(300, burger.getCalories());
    }
}