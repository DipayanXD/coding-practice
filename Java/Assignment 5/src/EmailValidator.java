import java.util.Scanner;

public class EmailValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        int at = email.indexOf('@');

        if (at <= 0 || at == email.length() - 1 || email.indexOf('@', at + 1) != -1) {
            System.out.println("Invalid email address.");
        } else {
            String user = email.substring(0, at);
            String domain = email.substring(at + 1).toLowerCase();
            System.out.println("Username: " + user);
            System.out.println("Domain: " + domain);

            if (domain.endsWith(".com") || domain.endsWith(".edu") || domain.endsWith(".in"))
                System.out.println("Valid domain extension.");
            else
                System.out.println("Invalid domain extension.");
        }
        sc.close();
    }
}
