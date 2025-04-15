import java.util.Arrays;
import java.util.List;

public class SimpleBurger extends Burger {

    public SimpleBurger() {
        super(Arrays.asList(
                Ingredient.PAO,
                Ingredient.CARNE,
                Ingredient.PAO
        ));
    }

    @Override
    public void add(Ingredient ingredient) {
        throw new UnsupportedOperationException("SimpleBurger não pode ser modificado!");
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("SimpleBurger não pode ser modificado!");
    }

}
