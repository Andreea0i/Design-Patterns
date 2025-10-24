package model;
import util.PizzaConfig;


public class Margherita implements Pizza {
    @Override
    public String getName() {
        return PizzaConfig.NAME_MARGHERITA;
    }
    @Override
    public double getBasePrice() {
        return PizzaConfig.PRICE_MARGHERITA;
    }

}
