interface PaymentProcessor {
    void processTransaction(double amount);
    void generateReceipt();
}

class UPIPayment implements PaymentProcessor {
    public void processTransaction(double amount) {
        System.out.println("Connecting to UPI VPA...");
        System.out.println("Payment Successful: " + amount);
    }
    public void generateReceipt() { System.out.println("UPI Receipt Generated."); }
}

class CreditCardPayment implements PaymentProcessor {
    public void processTransaction(double amount) {
        System.out.println("Verifying CVV and expiry date...");
        System.out.println("Payment Successful: " + amount);
    }
    public void generateReceipt() { System.out.println("Credit Card Receipt Generated."); }
}

public class PaymentDemo {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("1. UPI  2. Credit Card");
        System.out.print("Choose payment method: ");
        int choice = sc.nextInt();
        PaymentProcessor p;

        if (choice == 1) p = new UPIPayment();
        else if (choice == 2) p = new CreditCardPayment();
        else {
            System.out.println("Invalid choice.");
            sc.close();
            return;
        }
        p.processTransaction(1500.0);
        p.generateReceipt();
        sc.close();
    }
}
