import java.util.Arrays;
import java.util.List;

public class CheeseBurguer extends Burger {
    public CheeseBurguer(List<Ingredient> initialIngredients) {
        super(Arrays.asList(
                Ingredient.PAO,
                Ingredient.QUEIJO,
                Ingredient.CARNE,
                Ingredient.QUEIJO,
                Ingredient.PAO));

    }

    private boolean hasCheese() {
        if (!hasCheese()) {
            throw new IllegalArgumentException("O CheeseBurger tem de ter pelo menos uma camada de queijo");
        }
    return getItems().contains(Ingredient.QUEIJO);
    }

    @Override
    public void add(Ingredient ingredient) {
       if(getLayers() >= 5){
           throw new IllegalArgumentException("O CheeseBurger tem um maximo de 5 camadas");
       }
       super.add(ingredient);
    }

    @Override
    public void remove() {
        super.remove();
        if (!hasCheese()) {
            throw new IllegalStateException("CheeseBurger tem de ter pelo menos uma camada de queijo!");
        }
    }

    @Override
    public void replace(int index, Ingredient newIngredient) {
        super.replace(index, newIngredient);
        if (!hasCheese()) {
            throw new IllegalStateException("CheeseBurger tem de ter pelo menos uma camada de queijo!");
        }
    }

    @Override
    public void replace(Ingredient oldIngredient, Ingredient newIngredient) {
        super.replace(oldIngredient, newIngredient);
        if (!hasCheese()) {
            throw new IllegalStateException("CheeseBurger tem de ter pelo menos uma camada de queijo!");
        }
    }

    @Override
    public void addAll(Ingredient... ingredients) {
        if (getLayers() + ingredients.length > 5) {
            throw new IllegalStateException("CheeseBurger não pode ter mais de 5 camadas!");
        }

        for (Ingredient ingredient : ingredients) {
            super.add(ingredient);
        }

        if (!getItems().contains(Ingredient.QUEIJO)) {
            throw new IllegalStateException("CheeseBurger tem de ter pelo menos uma camada de queijo!");
        }
    }


}
