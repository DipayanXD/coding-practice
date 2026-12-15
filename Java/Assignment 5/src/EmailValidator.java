import java.util.Scanner;

public class EmailValidator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an email address: ");
        String email = input.nextLine().trim();

        int atPosition = email.indexOf('@');
        if (atPosition <= 0 || atPosition != email.lastIndexOf('@') || atPosition == email.length() - 1) {
            System.out.println("Invalid email address: use one @ symbol with text on both sides.");
            return;
        }

        String username = email.substring(0, atPosition);
        String domain = email.substring(atPosition + 1);
        String lowerDomain = domain.toLowerCase();

        System.out.println("Username: " + username);
        System.out.println("Domain: " + domain);

        if (lowerDomain.endsWith(".com") || lowerDomain.endsWith(".edu") || lowerDomain.endsWith(".in")) {
            System.out.println("Valid domain extension.");
        } else {
            System.out.println("Invalid domain extension. Allowed extensions: .com, .edu, .in");
        }
    }
}
