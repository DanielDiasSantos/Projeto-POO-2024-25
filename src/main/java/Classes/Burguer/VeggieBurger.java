package Classes.Burguer;

import AbstractClasses.Burger;
import Enums.Ingredient;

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
        List<Ingredient> layers = new ArrayList<>();
        layers.add(Ingredient.PAO); //pao base

        for (Ingredient ingredient : extras) {
            if (!isForbidden(ingredient)) {
                layers.add(ingredient);
            } else {
                throw new UnsupportedOperationException("Ingrediente proibido para Classes.Burguer.VeggieBurger: " + ingredient);
            }
        }

        layers.add(Ingredient.TOFU);
        layers.add(Ingredient.PAO); //pao topo
        return layers;
    }

    /**
     * verifica se um ingrediente é proibido em hamburguers vegetarianos
     * @param ingredient ingrediente a ser verificado
     * @return true se o ingrediente for proibido
     */
    private static boolean isForbidden(Ingredient ingredient) {
        return ingredient == Ingredient.CARNE ||
                ingredient == Ingredient.QUEIJO ||
                ingredient == Ingredient.PEIXE ||
                ingredient == Ingredient.OVO ||
                ingredient == Ingredient.KETCHUP;
    }
}
