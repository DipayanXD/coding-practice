import java.util.Scanner;

public class MultipleTryBlock {
    private int n;
    private int[] num;
    private static final Scanner sc = new Scanner(System.in);

    MultipleTryBlock(int n) {
        this.n = n;
        num = new int[n];
    }

    void inputArray() {
        for (int i = 0; i < n; i++) num[i] = sc.nextInt();
    }

    void calculation() {
        try {
            for (int i = 0; i < n; i++) {
                try {
                    System.out.println(num[i] / 0);
                } catch (ArithmeticException e) {
                    System.out.println("ArithmeticException caught.");
                }
            }
            System.out.println(num[n]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught.");
        } finally {
            System.out.println("This is message from finally block !!!");
        }
    }

    public static void main(String[] args) {
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        MultipleTryBlock obj = new MultipleTryBlock(n);
        System.out.println("Enter numbers:");
        obj.inputArray();
        obj.calculation();
    }
}
