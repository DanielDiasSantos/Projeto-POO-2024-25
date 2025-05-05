package Classes.Burguer;

import AbstractClasses.Burger;
import Enums.Ingredient;

import java.util.ArrayList;
import java.util.List;

public class BigBurger extends Burger {

    public BigBurger(Ingredient... extras) {
        super(initialLayers());

        // Adiciona os ingredientes extras
        for (Ingredient ingredient : extras) {
            super.add(ingredient);
        }
    }

    private static List<Ingredient> initialLayers() {
        List<Ingredient> layers = new ArrayList<>();
        layers.add(Ingredient.PAO);
        layers.add(Ingredient.CARNE);
        layers.add(Ingredient.PAO);
        return layers;
    }
}