public abstract class BankAccount {
    protected double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void showBalance() {
        System.out.printf("Current balance: %.2f%n", balance);
    }

    public abstract double calculateInterest();
}
