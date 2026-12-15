import java.util.Scanner;
public class GCD {
    public static void main(String[] args) {
        int x;
        int y;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a 1st number: ");
        x = Math.abs(s.nextInt());
        System.out.print("Enter a 2nd number: ");
        y = Math.abs(s.nextInt());
        while (y != 0) {
            int remainder = x % y;
            x = y;
            y = remainder;
        }
        System.out.println("GCD = " + x);
        s.close();
    }
}
