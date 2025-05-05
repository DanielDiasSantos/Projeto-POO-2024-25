package Classes.Beverage;

import AbstractClasses.AbsBeverage;
import Enums.Flavor;

public class Soda extends AbsBeverage {
    private static final int VOLUME = 50;
    private final Flavor flavor;
    private final boolean isDiet;

    public Soda(Flavor flavor, boolean isDiet) {
        super(VOLUME);
        if (flavor == null){
            throw new IllegalArgumentException("Enum.Flavor nao pode ser nulo");
        }
        this.flavor = flavor;
        this.isDiet = isDiet;
    }
    public String getFlavor(){
        switch(flavor){
            case LARANJA:
                return "Laranja";
            case LIMAO:
                return "Limão";
            default:
                throw new IllegalArgumentException("Enum.Flavor desconhecido");
        }
    }

    @Override
    public String getName() {
        return "Refrigerante";
    }

    @Override
    public String toString(){
        if (isDiet){
            return "Refrigerante de " + getFlavor() + " sem açúcar.";
        }
        return "Refrigerante de " + getFlavor() +".";
    }
}
