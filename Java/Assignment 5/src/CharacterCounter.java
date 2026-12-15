import java.util.Scanner;

public class CharacterCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String s = sc.nextLine().toLowerCase();
        int v = 0, c = 0, d = 0, sp = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                if ("aeiou".indexOf(ch) >= 0) v++;
                else c++;
            } else if (Character.isDigit(ch)) d++;
            else sp++;
        }

        System.out.println("Vowels: " + v);
        System.out.println("Consonants: " + c);
        System.out.println("Numbers: " + d);
        System.out.println("Special Characters: " + sp);
        sc.close();
    }
}
