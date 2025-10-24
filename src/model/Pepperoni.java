package model;
import util.PizzaConfig;

public class Pepperoni implements Pizza {
    @Override
    public String getName() {
        return "Pepperoni";
    }
    @Override
    public double getBasePrice() {
        return PizzaConfig.PRICE_PEPPERONI;
    }
}
