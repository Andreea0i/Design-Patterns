package Strategy;

public class StudentPricing implements PricingStrategy {
    @Override
    public double apply(double netPrice) {
        return netPrice * 0.9;
    }
}
