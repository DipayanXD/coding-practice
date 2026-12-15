import java.util.Scanner;

public class TitleCaseConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        String[] words = sentence.split(" ", -1);
        String titleCase = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (i > 0) {
                titleCase = titleCase + " ";
            }
            if (word.length() > 0) {
                String firstLetter = word.substring(0, 1).toUpperCase();
                String remainingLetters = word.substring(1).toLowerCase();
                titleCase = titleCase + firstLetter + remainingLetters;
            }
        }

        System.out.println("Title Case: " + titleCase);
    }
}
