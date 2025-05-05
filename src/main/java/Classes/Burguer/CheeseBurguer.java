package Classes.Burguer;

import AbstractClasses.Burger;
import Enums.Ingredient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CheeseBurguer extends Burger {
    public CheeseBurguer(List<Ingredient> initialIngredients) {
        super(new ArrayList<>(Arrays.asList(
                Ingredient.PAO,
                Ingredient.CARNE,
                Ingredient.QUEIJO,
                Ingredient.CARNE,
                Ingredient.PAO)));
    }

    @Override
    public void add(Ingredient ingredient) {
        if (getLayers() >= 5) {
            System.err.println("CheeseBurger não pode ter mais de 5 camadas!");
            return;
        }
        super.add(ingredient);
        if (getItemCount(Ingredient.QUEIJO) == 0) {
            System.err.println("CheeseBurger tem de ter pelo menos uma camada de queijo!");
        }
    }

    @Override
    public void remove(Ingredient ingredient) {
        super.remove(ingredient);
        if (getItemCount(Ingredient.QUEIJO) == 0) {
            System.err.println("CheeseBurger tem de ter pelo menos uma camada de queijo!");
            add(Ingredient.QUEIJO);
        }
    }


    @Override
    public void addAll(Ingredient... ingredients) {
        if (getLayers() + ingredients.length * 2 > 5) {
            System.err.println("CheeseBurger não pode exceder 5 camadas!");
            return;
        }
        super.addAll(ingredients);
    }
}
