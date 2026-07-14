package refactoring.strategy;

import java.util.HashMap;
import java.util.Map;

public class DiscountStrategyFactory {
    private final Map<String, DiscountStrategy> strategies = new HashMap<>();

    public void register(String couponCode, DiscountStrategy strategy) {
        strategies.put(couponCode, strategy);
    }

    public DiscountStrategy getStrategy(String couponCode) {
        return strategies.getOrDefault(couponCode, new NoDiscountStrategy());
    }
}
