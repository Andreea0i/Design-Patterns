package service;

import Strategy.PricingStrategy;
import model.Pizza;
import util.PizzaConfig;

public class PriceCalculator {
    private final PricingStrategy strategy;

    public PriceCalculator(PricingStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculateTotal(Pizza pizza, int quantity) {
        double net = pizza.getBasePrice() * quantity;
        double discounted = strategy.apply(net);
        double total = discounted * (1 + PizzaConfig.TAX_RATE);
        return total;
    }
}
