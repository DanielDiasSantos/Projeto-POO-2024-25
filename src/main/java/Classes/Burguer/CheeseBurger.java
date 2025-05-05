package Classes.Burguer;
import AbstractClasses.Burger;
import Enums.Ingredient;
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
        if (getLayers() >= 5) {
            System.err.println("CheeseBurger não pode ter mais de 5 camadas!");
            return;
        }
        super.add(ingredient);
        if (getItemCount(Ingredient.QUEIJO) == 0) {
            System.err.println("CheeseBurger tem de ter pelo menos uma camada de queijo!");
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
            System.err.println("CheeseBurger tem de ter pelo menos uma camada de queijo!");
            add(Ingredient.QUEIJO);
        }
    }

    /**
     * adiciona multiplos ingredientes
     * @param ingredients ingredientes a adicionar
     */
    @Override
    public void addAll(Ingredient... ingredients) {
        if (getLayers() + ingredients.length * 2 > 5) {
            System.err.println("CheeseBurger não pode exceder 5 camadas!");
            return;
        }
        super.addAll(ingredients);
    }
}

