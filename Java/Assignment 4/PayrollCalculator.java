public class PayrollCalculator {
    public static void main(String[] args) {
        if (args.length != 4) {
            System.out.println("Provide: Name BasicPay DA% HRA%");
            return;
        }

        try {
            String name = args[0];
            double basic = Double.parseDouble(args[1]);
            double da = Double.parseDouble(args[2]);
            double hra = Double.parseDouble(args[3]);

            double daAmount = basic * da / 100;
            double hraAmount = basic * hra / 100;
            double gross = basic + daAmount + hraAmount;

            System.out.println("----- SALARY SLIP -----");
            System.out.println("Employee: " + name);
            System.out.printf("Basic Pay: %.2f%n", basic);
            System.out.printf("DA: %.2f%n", daAmount);
            System.out.printf("HRA: %.2f%n", hraAmount);
            System.out.printf("Gross Salary: %.2f%n", gross);
        } catch (NumberFormatException e) {
            System.out.println("Enter valid numeric salary values.");
        }
    }
}
