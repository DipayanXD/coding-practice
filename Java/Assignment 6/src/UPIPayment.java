public class UPIPayment implements PaymentProcessor {
    private final String vpa;
    private double amount;
    private boolean successful;

    public UPIPayment(String vpa) {
        this.vpa = vpa;
    }

    @Override
    public void processTransaction(double amount) {
        this.amount = amount;
        System.out.println("Connecting to UPI VPA: " + vpa);
        successful = vpa.matches("[A-Za-z0-9._-]+@[A-Za-z0-9.-]+");
        System.out.println(successful ? "UPI payment successful." : "UPI payment failed: invalid VPA.");
    }

    @Override
    public void generateReceipt() {
        if (successful) {
            System.out.printf("UPI receipt | VPA: %s | Amount: %.2f | Status: SUCCESS%n", vpa, amount);
        } else {
            System.out.println("No receipt generated because the UPI payment failed.");
        }
    }
}
