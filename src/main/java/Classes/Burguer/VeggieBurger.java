package Classes.Burguer;

import AbstractClasses.Burger;
import Enums.Ingredient;
import Exceptions.InvalidIngredientException;

import java.util.ArrayList;
import java.util.List;

/**
 * representa um hamburguer vegetariono
 */
public class VeggieBurger extends Burger {
    /**
     * cria um hamburguer vegetariano
     * @param extras imgredientes adicionais
     */
    public VeggieBurger(Ingredient... extras) {
        super(buildVeggieBurger(extras));
    }
    private static List<Ingredient> buildVeggieBurger(Ingredient... extras) {
        List<Ingredient> validExtras = new ArrayList<>();

        Ingredient last = null;
        for (Ingredient ingredient : extras) {
            if (isForbidden(ingredient)) {
                throw new InvalidIngredientException("Ingrediente proibido: ", ingredient);
            }
            if (ingredient != last) { // evita duplicados seguidos
                validExtras.add(ingredient);
                last = ingredient;
            }
        }

        // Inverter extras para fazer espelho
        List<Ingredient> layers = new ArrayList<>();
        layers.add(Ingredient.PAO);
        layers.add(Ingredient.ALFACE);

        for (Ingredient ing : validExtras) {
            layers.add(ing);
        }

        layers.add(Ingredient.TOFU); // meio

        for (int i = validExtras.size() - 1; i >= 0; i--) {
            layers.add(validExtras.get(i));
        }

        layers.add(Ingredient.ALFACE);
        layers.add(Ingredient.PAO);

        return layers;
    }



    /**
     * verifica se um ingrediente é proibido em hamburguers vegetarianos
     * @param ingredient ingrediente a ser verificado
     * @return true se o ingrediente for proibido
     */
    public static boolean isForbidden(Ingredient ingredient) {
        return ingredient == Ingredient.CARNE ||
                ingredient == Ingredient.QUEIJO ||
                ingredient == Ingredient.PEIXE ||
                ingredient == Ingredient.OVO ||
                ingredient == Ingredient.KETCHUP;
    }

    @Override
    public Burger copy() {
        VeggieBurger copy = new VeggieBurger();
        copy.setLayers(new ArrayList<>(getItems()));
        return copy;
    }
}
