package model;
import util.PizzaConfig;

public class Cheese implements Pizza {
    @Override
    public String getName() {
        return PizzaConfig.NAME_CHEESE;
    }
    @Override
    public double getBasePrice() {
        return PizzaConfig.PRICE_CHEESE;
    }
}
