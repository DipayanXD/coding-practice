import java.util.Scanner;
import java.util.Arrays;

public class AnagramChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String a = sc.nextLine();
        System.out.print("Enter second string: ");
        String b = sc.nextLine();

        if (a.length() != b.length()) {
            System.out.println("Not Anagrams");
        } else {
            char[] x = a.toLowerCase().toCharArray();
            char[] y = b.toLowerCase().toCharArray();
            Arrays.sort(x);
            Arrays.sort(y);
            System.out.println(Arrays.equals(x, y) ? "Anagrams" : "Not Anagrams");
        }
        sc.close();
    }
}
