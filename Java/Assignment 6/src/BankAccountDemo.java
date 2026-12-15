abstract class BankAccount {
    double balance;
    void deposit(double amount) { balance += amount; }
    void showBalance() { System.out.println("Balance: " + balance); }
    abstract double calculateInterest();
}

class SavingsAccount extends BankAccount {
    double calculateInterest() { return balance * 4 / 100; }
}

class FixedDepositAccount extends BankAccount {
    double calculateInterest() { return balance * 7.5 / 100; }
}

public class BankAccountDemo {
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount();
        FixedDepositAccount f = new FixedDepositAccount();
        s.deposit(10000);
        f.deposit(10000);

        System.out.println("Savings Account:");
        s.showBalance();
        System.out.println("Interest: " + s.calculateInterest());
        System.out.println("Fixed Deposit Account:");
        f.showBalance();
        System.out.println("Interest: " + f.calculateInterest());
    }
}
