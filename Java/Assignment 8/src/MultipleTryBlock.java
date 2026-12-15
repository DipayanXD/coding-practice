import java.util.Scanner;

public class MultipleTryBlock {
    private int n;
    private int[] num;
    private static final Scanner SC = new Scanner(System.in);

    public MultipleTryBlock(int n) {
        this.n = n;
        this.num = new int[n];
    }

    public void inputArray() {
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            num[i] = SC.nextInt();
        }
    }

    public void calculation() {
        try {
            for (int i = 0; i < n; i++) {
                int result = num[i] / 0;
                System.out.println("Result: " + result);
            }
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        } finally {
            System.out.println("This is message from finally block !!!");
        }
    }

    public static void main(String[] args) {
        System.out.print("Enter array size n: ");
        int size = SC.nextInt();

        System.out.println("--- Case 1: Exception Occurs ---");
        MultipleTryBlock obj1 = new MultipleTryBlock(size);
        obj1.inputArray();
        obj1.calculation();

        System.out.println("\n--- Case 2: No Exception Occurs (n = 0) ---");
        MultipleTryBlock obj2 = new MultipleTryBlock(0);
        obj2.calculation();
        SC.close();
    }
}
