package Classes.Burguer;

import AbstractClasses.Burger;
import Enums.Ingredient;

import java.util.ArrayList;
import java.util.List;

/**
 * representa um hamburguer "BigBurger"
 */
public class BigBurger extends Burger {
    /**
     * construtor
     * @param extras ingredientes extra
     */
    public BigBurger(Ingredient... extras) {
        super(initialLayers());
        for (Ingredient ingredient : extras) {
            super.add(ingredient);
            super.add(ingredient);
        }
    }

    public BigBurger() {
        super(initialLayers());
    }

    /**
     * define a estrutura base de um BigBurger
     * @return uma lista com os ingredientes
     */
    private static List<Ingredient> initialLayers() {
        List<Ingredient> layers = new ArrayList<>();
        layers.add(Ingredient.PAO);
        layers.add(Ingredient.CARNE);
        layers.add(Ingredient.PAO);
        return layers;
    }

    @Override
    public Burger copy() {
        BigBurger copy = new BigBurger(); // chama o construtor base com estrutura normal
        copy.setLayers(new ArrayList<>(getItems())); // copia o estado atual completo
        return copy;
    }


}