
import java.util.Scanner;

/**
 * Calculates the quotient of two integers.
 */
public class Exceptions {

    /**
     * Divides the first number by the second number.
     *
     * @param first the dividend
     * @param second the divisor
     * @return the quotient
     * @throws IllegalArgumentException if the second number is zero or negative
     */
    public static double quotient(int first, int second) {
        if (second <= 0) {
            throw new IllegalArgumentException(
                    "The second number must be positive.");
        }

        return (double) first / second;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter first integer: ");
            int first = scanner.nextInt();

            System.out.print("Enter second integer: ");
            int second = scanner.nextInt();

            System.out.println("Quotient: " + quotient(first, second));

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter integers only.");
        }
    }
}
