import java.util.Scanner;

public class CharacterCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine().toLowerCase();

        int vowels = 0;
        int consonants = 0;
        int numbers = 0;
        int specialCharacters = 0; // Includes spaces.

        for (int i = 0; i < sentence.length(); i++) {
            char character = sentence.charAt(i);
            if (Character.isLetter(character)) {
                if ("aeiou".indexOf(character) >= 0) {
                    vowels++;
                } else {
                    consonants++;
                }
            } else if (Character.isDigit(character)) {
                numbers++;
            } else {
                specialCharacters++;
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Numbers: " + numbers);
        System.out.println("Special characters (including spaces): " + specialCharacters);
    }
}
