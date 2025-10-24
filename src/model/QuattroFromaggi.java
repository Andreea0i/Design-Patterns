package model;
import util.PizzaConfig;

public class QuattroFromaggi implements Pizza{
    @Override
    public String getName() {
        return "Quattro Fromaggi";
    }
    @Override
    public double getBasePrice() {
        return PizzaConfig.PRICE_QUATTROFROMAGGI;
    }
}
