
import java.util.Scanner;

/**
 * Validates an email address.
 */
public class Exceptions {

    /**
     * Checks whether the email address is valid.
     *
     * @param email the email address
     * @throws IllegalArgumentException if the email is invalid
     */
    public static void checkEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if (!email.matches(regex)) {
            throw new IllegalArgumentException("Invalid email address.");
        }

        System.out.println("Email is valid.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter your email: ");
            String email = scanner.nextLine();

            checkEmail(email);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
