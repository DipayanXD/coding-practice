public class Problem5 {
    public static void main(String[] args) {
        if (args.length != 4) {
            System.out.println("Error: Provide exactly four arguments: <employee name> <basic pay> <DA %> <HRA %>.");
            System.out.println("Example: java PayrollCalculator \"Riya Das\" 25000 10 20");
            return;
        }

        try {
            String employeeName = args[0];
            double basicPay = Double.parseDouble(args[1]);
            double daPercentage = Double.parseDouble(args[2]);
            double hraPercentage = Double.parseDouble(args[3]);

            double daAmount = basicPay * daPercentage / 100.0;
            double hraAmount = basicPay * hraPercentage / 100.0;
            double grossSalary = basicPay + daAmount + hraAmount;

            System.out.println("========== SALARY SLIP ==========");
            System.out.println("Employee Name : " + employeeName);
            System.out.printf("Basic Pay     : %.2f%n", basicPay);
            System.out.printf("DA (%.2f%%)    : %.2f%n", daPercentage, daAmount);
            System.out.printf("HRA (%.2f%%)   : %.2f%n", hraPercentage, hraAmount);
            System.out.println("---------------------------------");
            System.out.printf("Gross Salary  : %.2f%n", grossSalary);
            System.out.println("=================================");
        } catch (NumberFormatException e) {
            System.out.println("Error: Basic Pay, DA percentage, and HRA percentage must be valid numbers.");
        }
    }
}
