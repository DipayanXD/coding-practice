public class AbstractBankDemo {
    public static void main(String[] args) {
        double depositAmount = 10000.0;
        BankAccount savings = new SavingsAccount(0.0);
        BankAccount fixedDeposit = new FixedDepositAccount(0.0);

        savings.deposit(depositAmount);
        fixedDeposit.deposit(depositAmount);

        System.out.println("Savings Account (4% annual interest)");
        savings.showBalance();
        System.out.printf("One-year interest: %.2f%n%n", savings.calculateInterest());

        System.out.println("Fixed Deposit Account (7.5% annual interest)");
        fixedDeposit.showBalance();
        System.out.printf("One-year interest: %.2f%n", fixedDeposit.calculateInterest());
    }
}
