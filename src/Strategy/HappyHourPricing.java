package Strategy;

public class HappyHourPricing implements PricingStrategy {
    @Override
    public double apply(double netPrice) {
        return netPrice * 0.8;
    }
}
