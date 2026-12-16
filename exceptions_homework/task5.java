
import java.util.Scanner;

/**
 * Calculates the square root of a number.
 */
public class Exceptions {

    /**
     * Calculates the square root of a number.
     *
     * @param number the input number
     * @return the square root
     * @throws IllegalArgumentException if the number is negative
     */
    public static double squareRoot(double number) {
        if (number < 0) {
            throw new IllegalArgumentException("Invalid number");
        }

        return Math.sqrt(number);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            double number = scanner.nextDouble();

            System.out.println("Square root: " + squareRoot(number));

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid number");
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid number");
        } finally {
            System.out.println("Good bye");
        }
    }
}
