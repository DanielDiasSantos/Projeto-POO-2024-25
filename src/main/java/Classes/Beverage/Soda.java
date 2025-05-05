package Classes.Beverage;

import AbstractClasses.AbsBeverage;
import Enums.Flavor;

/**
 * representa um refrigerante com sabor laranja ou limão, pode ser diet ou nao
 */
public class Soda extends AbsBeverage {
    private static final int VOLUME = 50;
    private final Flavor flavor;
    private final boolean isDiet;

    /**
     * construtor classe soda
     * @param flavor sabor do refrigernate
     * @param isDiet define se é com ou sem açucar
     */
    public Soda(Flavor flavor, boolean isDiet) {
        super(VOLUME);
        if (flavor == null){
            throw new IllegalArgumentException("Enum.Flavor nao pode ser nulo");
        }
        this.flavor = flavor;
        this.isDiet = isDiet;
    }

    /**
     * retorna o sabor
     * @return sabor
     */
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

