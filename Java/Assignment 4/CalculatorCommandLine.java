public class CalculatorCommandLine {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Error: Provide exactly three arguments.");
            return;
        }

        try {
            int a = Integer.parseInt(args[0]);
            String op = args[1];
            int b = Integer.parseInt(args[2]);
            int result;

            switch (op) {
                case "+": result = a + b; break;
                case "-": result = a - b; break;
                case "x": result = a * b; break;
                case "/":
                    if (b == 0) {
                        System.out.println("Warning: Division by zero is not allowed.");
                        return;
                    }
                    result = a / b;
                    break;
                default:
                    System.out.println("Invalid operator.");
                    return;
            }
            System.out.println("Result: " + result);
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid integers.");
        }
    }
}
