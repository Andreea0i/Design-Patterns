package service;

import model.Pizza;
import util.PizzaConfig;

public class PriceCalculator {

    public double calculateTotal(Pizza pizza, int quantity) {
        double net = pizza.getBasePrice() * quantity;
        double total = net * (1 + PizzaConfig.TAX_RATE);
        return total;
    }
}
