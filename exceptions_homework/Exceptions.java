
import java.util.Scanner;

/**
 * Calculates the reciprocal of an integer.
 */
public class Exceptions {

    /**
     * Calculates the reciprocal of a number.
     *
     * @param number the input number
     * @return the reciprocal of the number
     * @throws ArithmeticException if the number is zero
     */
    public static double reciprocal(int number) {
        if (number == 0) {
            throw new ArithmeticException("Cannot calculate reciprocal of zero.");
        }

        return 1.0 / number;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int number = scanner.nextInt();

            System.out.println("Reciprocal: " + reciprocal(number));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: Invalid input.");
        }
    }
}
