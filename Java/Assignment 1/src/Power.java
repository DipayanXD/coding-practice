import java.util.Scanner;
public class Power {
    public static void main(String[] args) {
        int x, y;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number: ");
        x = s.nextInt();
        System.out.print("Enter the power: ");
        y = s.nextInt();

        double result = 1;
        long exponent = Math.abs((long) y);
        for (long i = 0; i < exponent; i++) {
            result *= x;
        }

        if (y < 0) {
            if (x == 0) {
                System.out.println("Zero cannot have a negative power.");
                return;
            }
            result = 1 / result;
        }

        System.out.println(x + "^" + y + " = " + result);
    }
}
