package Classes.Beverage;

import AbstractClasses.AbsBeverage;

/**
 * representa uma bebida do tipo agua
 */
public class Water extends AbsBeverage {
    private static final int VOLUME = 100;

    /**
     * construtor que cria uma agua
     */
    public Water() {
        super(VOLUME);
    }

    /**
     * retorna um nome da bebida
     * @return "Agua"
     */
    @Override
    public String getName() {
        return "Agua";
    }

    /**
     * retrona uma descrição
     * @return string
     */
    @Override
    public String toString(){
        return "Agua é vida." + getVolume() +"cl de natureza pura.";
    }
}

