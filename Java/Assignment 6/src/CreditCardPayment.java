import java.time.YearMonth;
import java.time.format.DateTimeParseException;

public class CreditCardPayment implements PaymentProcessor {
    private final String cvv;
    private final String expiry;
    private double amount;
    private boolean successful;

    public CreditCardPayment(String cvv, String expiry) {
        this.cvv = cvv;
        this.expiry = expiry;
    }

    private boolean isValidExpiry() {
        if (!expiry.matches("(0[1-9]|1[0-2])/\\d{2}")) {
            return false;
        }
        try {
            YearMonth expiryMonth = YearMonth.of(
                2000 + Integer.parseInt(expiry.substring(3)),
                Integer.parseInt(expiry.substring(0, 2))
            );
            return !expiryMonth.isBefore(YearMonth.now());
        } catch (DateTimeParseException | NumberFormatException e) {
            return false;
        }
    }

    @Override
    public void processTransaction(double amount) {
        this.amount = amount;
        System.out.println("Verifying demo card CVV and expiry date...");
        successful = cvv.matches("\\d{3}") && isValidExpiry();
        System.out.println(successful ? "Credit card payment successful." : "Credit card payment failed: invalid CVV or expired/invalid expiry date.");
    }

    @Override
    public void generateReceipt() {
        if (successful) {
            System.out.printf("Card receipt | Expiry: %s | Amount: %.2f | Status: SUCCESS%n", expiry, amount);
        } else {
            System.out.println("No receipt generated because the card payment failed.");
        }
    }
}
