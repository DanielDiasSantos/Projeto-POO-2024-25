package Classes.Beverage;

import AbstractClasses.AbsBeverage;
import Enums.Flavor;

/**
 * representa um sumo com sabor laranja e limao
 */
public class Juice extends AbsBeverage {
    private static final int VOLUME = 33;
    private static int orangeCount = 0;
    private static int lemonCount = 0;

    private final Flavor flavor;

    /**
     * cria um novo sumo com sabor determinado automaticamente
     * @param flavor do sumo
     */
    public Juice(Flavor flavor) {
        super(VOLUME);
        this.flavor = determineNextFlavor();
    }

    /**
     * determina o procimo sabor com base na contagem de produção
     * @return o sabor do proximo sumo (laranja ou limao)
     */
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

    /**
     * devolve o nome do sabor do sumo
     * @return sabor
     */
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

    /**
     * devolve o nome da bebida
     * @return nome
     */
    @Override
    public String getName() {
        return "Sumo";
    }

    /**
     * descrição do sumo
     * @return descrição textual da bebida
     */
    @Override
    public String toString() {
        return "Sumo de "+ getFlavor()+"natural.";
    }

    /**
     * reinicia a contagem de produção para laranja e limao
     */
    public static void resetProductionCount() {
        orangeCount = 0;
        lemonCount = 0;
    }
}
