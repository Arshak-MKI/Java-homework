
import java.util.Scanner;

/**
 * Divides two numbers.
 */
public class Exceptions {

    /**
     * Divides the first number by the second number.
     *
     * @param first the dividend
     * @param second the divisor
     * @return the division result
     * @throws ArithmeticException if the second number is zero
     */
    public static double divide(double first, double second) {
        if (second == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }

        return first / second;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            double first = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double second = scanner.nextDouble();

            System.out.println("Result: " + divide(first, second));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Invalid input.");
        }
    }
}
