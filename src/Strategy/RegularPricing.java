package Strategy;

public class RegularPricing implements PricingStrategy {
    @Override
    public double apply(double netPrice) {
        return netPrice;
    }
}
