package refactoring.strategy;

public class AlumniDiscountStrategy implements DiscountStrategy {
    @Override
    public double apply(double originalPrice) {
        return originalPrice - 500000;
    }
}
