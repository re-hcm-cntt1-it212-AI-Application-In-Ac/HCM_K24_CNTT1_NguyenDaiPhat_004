package refactoring.payment;

public class BankTransferPaymentProcessor implements PaymentProcessor {
    @Override
    public void process(double amount) {
        System.out.println("Waiting for manual confirmation for amount: " + amount);
    }
}
