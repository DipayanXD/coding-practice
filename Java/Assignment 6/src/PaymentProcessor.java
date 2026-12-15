public interface PaymentProcessor {
    void processTransaction(double amount);
    void generateReceipt();
}
