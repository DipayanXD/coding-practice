import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine(), rev = "";

        for (int i = s.length() - 1; i >= 0; i--)
            rev = rev + s.charAt(i);

        System.out.println("Reversed: " + rev);
        if (s.equalsIgnoreCase(rev))
            System.out.println("Palindrome");
        else
            System.out.println("Not a palindrome");
        sc.close();
    }
}
