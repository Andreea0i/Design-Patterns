package model;
import util.PizzaConfig;


public class Margherita implements Pizza {
    @Override
    public String getName() {
        return "Margherita";
    }
    @Override
    public double getBasePrice() {
        return PizzaConfig.PRICE_MARGHERITA;
    }

}
