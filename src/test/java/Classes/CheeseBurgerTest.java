package Classes;
import Classes.Burguer.CheeseBurger;
import Enums.Ingredient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CheeseBurgerTest {

    private CheeseBurger burger;
    private List<Ingredient> ingredients;

    @BeforeEach
    void setUp(){
<<<<<<< Updated upstream:src/test/java/Classes/CheeseBurguerTest.java
        burger = new CheeseBurguer();
=======
        burger = new CheeseBurger();
>>>>>>> Stashed changes:src/test/java/Classes/CheeseBurgerTest.java
        ingredients = Arrays.asList(
                Ingredient.PAO,
                Ingredient.CARNE,
                Ingredient.QUEIJO,
                Ingredient.CARNE,
                Ingredient.PAO
        );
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

    @Test
    void addAfterRemoving() {
        int count = burger.getItemCount(Ingredient.CARNE);

        burger.remove(Ingredient.CARNE);
        assertEquals(count - 1, burger.getItemCount(Ingredient.CARNE));

        // Só adiciona se não ultrapassar o limite de 5 camadas
        if (burger.getLayers() < 5) {
            burger.add(Ingredient.CARNE);
            assertEquals(count, burger.getItemCount(Ingredient.CARNE));
        } else {
            fail("Não foi possível adicionar carne: número máximo de camadas atingido.");
        }
    }

}