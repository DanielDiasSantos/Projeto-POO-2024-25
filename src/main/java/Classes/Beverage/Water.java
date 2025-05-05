package Classes.Beverage;

import AbstractClasses.AbsBeverage;

public class Water extends AbsBeverage {
    private static final int VOLUME = 100;
    public Water() {
        super(VOLUME);
    }

    @Override
    public String getName() {
        return "Água";
    }

    @Override
    public String toString(){
        return "Água é vida." + getVolume() +"cl de natureza pura.";
    }
}


// commit de teste