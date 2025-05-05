package Classes.Burguer;
import AbstractClasses.Burger;
import Enums.Ingredient;

import java.util.ArrayList;
import java.util.Arrays;

public class SimpleBurger extends Burger {

    public SimpleBurger() {
        super(new ArrayList<>(Arrays.asList(
                Ingredient.PAO,
                Ingredient.CARNE,
                Ingredient.PAO
        )));
    }

    @Override
    public void add(Ingredient ingredient) {
        throw new UnsupportedOperationException("Classes.Burguer.SimpleBurger não pode ser modificado!");
    }

    @Override
    public void remove(Ingredient ingredient) {
        throw new UnsupportedOperationException("Classes.Burguer.SimpleBurger não pode ser modificado!");
    }

}
