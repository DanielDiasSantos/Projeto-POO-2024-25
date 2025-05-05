package AbstractClasses;
import Interfaces.Beverage;

/**
 * Classe abstrata que implementa a interface Beverage
 */
public abstract class AbsBeverage implements Beverage {
    /**
     * Volume da bebida
     */
    protected int volume;

    /**
     * construtor da classe
     * @param volume da bebida em centilitros
     */
    public AbsBeverage(int volume){
    if (volume <= 0){
        throw new IllegalArgumentException("Volume deve ser um valor positivo");
    }
    this.volume = volume;
}
    /**
     * mostra o volume da bebida
     * @return volume
     */
    @Override
    public int getVolume() {
        return volume;
    }
}
