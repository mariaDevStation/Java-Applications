import java.util.Scanner;

public class PasswordValidator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        int minLength = 8;
        int digitCount = 0;
        boolean hasLetter = false;

        // Check length
        if (password.length() < minLength) {
            System.out.println("Password must be at least " + minLength + " characters long.");
            return;
        }

        // Iterate through characters
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isDigit(c)) {
                digitCount++;
            }

            if (Character.isLetter(c)) {
                hasLetter = true;
            }
        }

        // Validate rules
        if (!hasLetter) {
            System.out.println("Password must contain at least one letter.");
            return;
        }

        if (digitCount < 2) {
            System.out.println("Password must contain at least two digits.");
            return;
        }

        // If all rules pass
        System.out.println("Password is valid.");
    }
}
