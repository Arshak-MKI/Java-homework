
import java.util.Scanner;

/**
 * Calculates the sum of array elements.
 */
public class Exceptions {

    /**
     * Calculates the sum of an integer array.
     *
     * @param array the input array
     * @return the sum of its elements
     */
    public static int arraySum(int[] array) {
        int sum = 0;

        for (int number : array) {
            sum += number;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter array size: ");
            int size = scanner.nextInt();

            if (size < 0) {
                throw new IllegalArgumentException("Array size cannot be negative.");
            }

            int[] array = new int[size];

            System.out.println("Enter array elements:");

            for (int i = 0; i < size; i++) {
                array[i] = scanner.nextInt();
            }

            System.out.println("Sum: " + arraySum(array));

        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter integers only.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
