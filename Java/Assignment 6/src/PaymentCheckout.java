import java.util.Scanner;

public class PaymentCheckout {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("===== E-commerce Checkout =====");
        System.out.println("1. UPI Payment");
        System.out.println("2. Credit Card Payment");
        System.out.print("Choose a payment method (1 or 2): ");
        String choice = input.nextLine().trim();

        System.out.print("Enter transaction amount: ");
        double amount;
        try {
            amount = Double.parseDouble(input.nextLine().trim());
            if (amount <= 0) {
                System.out.println("Amount must be greater than zero.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return;
        }

        PaymentProcessor processor;
        if (choice.equals("1")) {
            System.out.print("Enter demo UPI VPA (e.g. riya@bank): ");
            processor = new UPIPayment(input.nextLine().trim());
        } else if (choice.equals("2")) {
            System.out.print("Enter demo CVV (3 digits): ");
            String cvv = input.nextLine().trim();
            System.out.print("Enter expiry date (MM/YY): ");
            String expiry = input.nextLine().trim();
            processor = new CreditCardPayment(cvv, expiry);
        } else {
            System.out.println("Invalid payment method selection.");
            return;
        }

        processor.processTransaction(amount);
        processor.generateReceipt();
    }
}
