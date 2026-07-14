package refactoring.strategy;

public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public double apply(double originalPrice) {
        return originalPrice;
    }
}
