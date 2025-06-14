package Classes.Burguer;
import AbstractClasses.Burger;
import Enums.Ingredient;
import Exceptions.InvalidIngredientException;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * representa um haburguer simples
 */
public class SimpleBurger extends Burger {

    /**
     * contrutor do simpleburguer
     */
    public SimpleBurger() {
        super(new ArrayList<>(Arrays.asList(
                Ingredient.PAO,
                Ingredient.CARNE,
                Ingredient.PAO
        )));
    }

    /**
     * impede a adição de novos ingredientes
     * @param ingredient ingrediente a adicionar
     */
    @Override
    public void add(Ingredient ingredient) {
        throw new InvalidIngredientException("SimpleBurger não pode ser modificado!");
    }

    /**
     * impede a remoção de imgredientes
     * @param ingredient ingrediente a remover
     */
    @Override
    public void remove(Ingredient ingredient) {
        throw new InvalidIngredientException("SimpleBurger não pode ser modificado!");
    }

    @Override
    public Burger copy() {
        return new SimpleBurger();
    }

}
