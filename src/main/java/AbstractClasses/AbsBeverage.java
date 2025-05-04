package AbstractClasses;

import Interfaces.Beverage;

public abstract class AbsBeverage implements Beverage {
protected int volume;

public AbsBeverage(int volume){
    if (volume <= 0){
        throw new IllegalArgumentException("Volume deve ser um valor positivo");
    }
    this.volume = volume;
}

    @Override
    public int getVolume() {
        return volume;
    }


}
