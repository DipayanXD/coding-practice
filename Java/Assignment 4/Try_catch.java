public class Try_catch {

    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int result = a / b; // Throws ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.   " + e.getMessage());
        }
        System.out.println("Execution continues smoothly.");
    }

}
