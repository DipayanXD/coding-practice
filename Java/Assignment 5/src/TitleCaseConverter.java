import java.util.Scanner;

public class TitleCaseConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String s = sc.nextLine().trim();
        String result = "";

        if (!s.isEmpty()) {
            String[] words = s.split(" ");
            for (String w : words) {
                if (w.isEmpty()) continue;
                if (!result.isEmpty()) result += " ";
                result += w.substring(0, 1).toUpperCase() + w.substring(1).toLowerCase();
            }
        }

        System.out.println("Title Case: " + result);
        sc.close();
    }
}
