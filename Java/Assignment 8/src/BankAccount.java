public class BankAccount {
    private double balance = 5000.0;

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance)
            throw new InsufficientFundsException("Withdrawal failed: Insufficient balance.");
        balance -= amount;
        System.out.println("Remaining Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        try {
            b.withdraw(2500.0);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }
}
