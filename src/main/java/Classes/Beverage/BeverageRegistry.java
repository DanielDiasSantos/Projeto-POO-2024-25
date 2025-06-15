package Classes.Beverage;

import Interfaces.Beverage;
import java.util.ArrayList;
import java.util.List;

public class BeverageRegistry {

    private static final List<Beverage> CreatedBeverages = new ArrayList<>();

    public static void addBeverage(Beverage beverage) {
        CreatedBeverages.add(beverage);
    }

    public static List<Beverage> getCreatedBeverages() {
        return CreatedBeverages;
    }

}
