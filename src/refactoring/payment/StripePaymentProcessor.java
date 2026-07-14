package refactoring.payment;

public class StripePaymentProcessor implements PaymentProcessor {
    @Override
    public void process(double amount) {
        System.out.println("Processing international card for amount: " + amount);
    }
}
