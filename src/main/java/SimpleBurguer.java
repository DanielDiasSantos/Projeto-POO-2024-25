import java.util.List;

public class SimpleBurguer extends Burger{
    public SimpleBurguer() {
        super(List.of(Ingredient.PÃO, Ingredient.CARNE, Ingredient.PÃO));
    }

    @Override
    public void add(Ingredient ingredient){
        throw new UnsupportedOperationException("O Simple Burguer não pode sser mudificado");
    }
}
