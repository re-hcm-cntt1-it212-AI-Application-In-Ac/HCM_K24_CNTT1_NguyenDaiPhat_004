package refactoring.payment;

import java.util.HashMap;
import java.util.Map;

public class PaymentProcessorFactory {
    private final Map<String, PaymentProcessor> processors = new HashMap<>();

    public void register(String paymentType, PaymentProcessor processor) {
        processors.put(paymentType, processor);
    }

    public PaymentProcessor getProcessor(String paymentType) {
        if (!processors.containsKey(paymentType)) {
            throw new IllegalArgumentException("Unsupported payment type: " + paymentType);
        }
        return processors.get(paymentType);
    }
}
