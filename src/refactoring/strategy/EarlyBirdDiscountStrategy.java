package refactoring.strategy;

public class EarlyBirdDiscountStrategy implements DiscountStrategy {
    @Override
    public double apply(double originalPrice) {
        return originalPrice * 0.7;
    }
}
