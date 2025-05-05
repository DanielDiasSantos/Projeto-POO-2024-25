package Classes.Burguer;

import AbstractClasses.Burger;
import Enums.Ingredient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * representa um hamburguer dotipo "CheeseBurguer"
 */
public class CheeseBurger extends Burger {
    private static final int MAX_CAMADAS = 5;
    /**
     * construtor que cria um cheeseBurguer
     */
<<<<<<< Updated upstream:src/main/java/Classes/Burguer/CheeseBurguer.java
    public CheeseBurguer() {
=======
    public CheeseBurger() {
>>>>>>> Stashed changes:src/main/java/Classes/Burguer/CheeseBurger.java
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
<<<<<<< Updated upstream:src/main/java/Classes/Burguer/CheeseBurguer.java
        if (getLayers() >= 5) {
            throw new IllegalArgumentException("CheeseBurger não pode ter mais de 5 camadas!");
=======
        if (getLayers() >= MAX_CAMADAS) {
            System.err.println("CheeseBurger não pode ter mais de 5 camadas!");
            return;
>>>>>>> Stashed changes:src/main/java/Classes/Burguer/CheeseBurger.java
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
<<<<<<< Updated upstream:src/main/java/Classes/Burguer/CheeseBurguer.java
        if (getLayers() + ingredients.length * 2 > 5) {
            throw new IllegalArgumentException("CheeseBurger não pode exceder 5 camadas!");
=======
        if (getLayers() + ingredients.length * 2 > MAX_CAMADAS) {
            System.err.println("CheeseBurger não pode exceder 5 camadas!");
            return;
>>>>>>> Stashed changes:src/main/java/Classes/Burguer/CheeseBurger.java
        }
        super.addAll(ingredients);
    }
}
