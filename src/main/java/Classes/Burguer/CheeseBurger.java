package Classes.Burguer;
import AbstractClasses.Burger;
import Enums.Ingredient;
import Exceptions.InvalidBurgerException;
import Exceptions.InvalidIngredientException;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Representa um hamburger do tipo CheeseBurger
 */
public class CheeseBurger extends Burger {
    /**
     * construtor que cria um cheeseBurguer
     */
    public CheeseBurger() {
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
        if (getLayers() + 2 > 5) {
            throw new InvalidBurgerException("CheeseBurger não pode ter mais de 5 camadas!");
        }
        super.add(ingredient);
        //apos adicionar garante que ainda ha queijo
        if (getItemCount(Ingredient.QUEIJO) == 0) {
            throw new InvalidIngredientException("CheeseBurger tem de ter pelo menos uma camada de queijo!");
        }
    }

    /**
     * remove um ingrediente
     * @param ingredient ingrediente a remover
     */
    @Override
    public void remove(Ingredient ingredient) {
        if (ingredient == Ingredient.QUEIJO && getItemCount(Ingredient.QUEIJO) == 1) {
            throw new InvalidIngredientException("Não pode remover o único queijo do CheeseBurger!");
        }
        super.remove(ingredient);
    }

    /**
     * adiciona multiplos ingredientes
     * @param ingredients ingredientes a adicionar
     */
    @Override
    public void addAll(Ingredient... ingredients) {
        if (getLayers() + ingredients.length * 2 > 5) {
            throw new InvalidBurgerException("CheeseBurger não pode exceder 5 camadas!");
        }
        super.addAll(ingredients);
    }

    @Override
    public Burger copy() {
        CheeseBurger copy = new CheeseBurger();
        copy.setLayers(new ArrayList<>(getItems()));
        return copy;
    }
}

