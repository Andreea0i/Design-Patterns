package model;
import util.PizzaConfig;

public class Pepperoni implements Pizza {
    @Override
    public String getName() {
        return PizzaConfig.NAME_PEPPERONI;
    }
    @Override
    public double getBasePrice() {
        return PizzaConfig.PRICE_PEPPERONI;
    }
}
