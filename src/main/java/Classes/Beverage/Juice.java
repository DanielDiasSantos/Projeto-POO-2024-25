package Classes.Beverage;

import AbstractClasses.AbsBeverage;
import Enums.Flavor;

public class Juice extends AbsBeverage {
    private static final int VOLUME = 33;
    private static int orangeCount = 0;
    private static int lemonCount = 0;

    private final Flavor flavor;

    public Juice(Flavor flavor) {
        super(VOLUME);
        this.flavor = determineNextFlavor();
    }

    private Flavor determineNextFlavor() {
        if (orangeCount < 2) {
            orangeCount++;
            return Flavor.LARANJA;
        } else {
            orangeCount = 0;
            lemonCount++;
            return Flavor.LIMAO;
        }
    }

    public String getFlavor(){
        switch(flavor){
            case LARANJA:
                return "Laranja";
            case LIMAO:
                return "Limão";
            default:
                throw new IllegalArgumentException("Flavor desconhecido");
        }
    }

    @Override
    public String getName() {
        return "Sumo";
    }
    @Override
    public String toString() {
        return "Sumo de"+ getFlavor()+"natural.";
    }

    public static void resetProductionCount() {
        orangeCount = 0;
        lemonCount = 0;
    }
}
