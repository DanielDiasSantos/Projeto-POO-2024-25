package Classes.Burguer;

import AbstractClasses.Burger;
import Enums.Ingredient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * representa um hamburguer dotipo "CheeseBurguer"
 */
public class CheeseBurguer extends Burger {
    /**
     * construtor que cria um cheeseBurguer
     */
    public CheeseBurguer() {
        super(new ArrayList<>(Arrays.asList(
                Ingredient.PAO,
                Ingredient.CARNE,
                Ingredient.QUEIJO,
                Ingredient.CARNE,
                Ingredient.PAO)));
    }

    /**
     * adiciona um ingrediente
     * @param ingredient ingrediente a adicionar
     */
    @Override
    public void add(Ingredient ingredient) {
        if (getLayers() >= 5) {
            throw new IllegalArgumentException("CheeseBurger não pode ter mais de 5 camadas!");
        }
        super.add(ingredient);
        if (getItemCount(Ingredient.QUEIJO) == 0) {
            throw new IllegalArgumentException("CheeseBurger tem de ter pelo menos uma camada de queijo!");
        }
    }

    /**
     * remove um ingrediente
     * @param ingredient ingrediente a remover
     */
    @Override
    public void remove(Ingredient ingredient) {
        super.remove(ingredient);
        if (getItemCount(Ingredient.QUEIJO) == 0) {
            add(Ingredient.QUEIJO);
            throw new IllegalArgumentException("CheeseBurger tem de ter pelo menos uma camada de queijo!");
        }
    }

    /**
     * adiciona multiplos ingredientes
     * @param ingredients ingredientes a adicionar
     */
    @Override
    public void addAll(Ingredient... ingredients) {
        if (getLayers() + ingredients.length * 2 > 5) {
            throw new IllegalArgumentException("CheeseBurger não pode exceder 5 camadas!");
        }
        super.addAll(ingredients);
    }
}
