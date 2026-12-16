
import java.util.Scanner;

/**
 * Validates the user's age.
 */
public class Exceptions {

    /**
     * Checks whether the age is valid.
     *
     * @param age the user's age
     * @throws IllegalArgumentException if age is negative or greater than 120
     */
    public static void checkAge(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Invalid age.");
        }

        System.out.println("Age is valid.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");
            int age = scanner.nextInt();

            checkAge(age);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter an integer.");
        }
    }
}
