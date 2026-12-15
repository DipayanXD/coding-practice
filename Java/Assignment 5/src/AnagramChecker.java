import java.util.Arrays;
import java.util.Scanner;

public class AnagramChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first string: ");
        String first = input.nextLine();
        System.out.print("Enter the second string: ");
        String second = input.nextLine();

        // Compare lengths first, as required by the assignment.
        if (first.length() != second.length()) {
            System.out.println("The strings are not anagrams.");
            return;
        }

        char[] firstCharacters = first.toLowerCase().toCharArray();
        char[] secondCharacters = second.toLowerCase().toCharArray();
        Arrays.sort(firstCharacters);
        Arrays.sort(secondCharacters);

        if (Arrays.equals(firstCharacters, secondCharacters)) {
            System.out.println("The strings are anagrams.");
        } else {
            System.out.println("The strings are not anagrams.");
        }
    }
}
