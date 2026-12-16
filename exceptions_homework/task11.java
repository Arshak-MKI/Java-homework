
import java.util.Scanner;

/**
 * Performs different operations on a string.
 */
public class Exceptions {

    /**
     * Converts a string to uppercase.
     *
     * @param text the input string
     * @return the uppercase string
     * @throws IllegalArgumentException if the string is null or empty
     */
    public static String toUpperCase(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("String cannot be null or empty.");
        }

        return text.toUpperCase();
    }

    /**
     * Reverses a string.
     *
     * @param text the input string
     * @return the reversed string
     * @throws IllegalArgumentException if the string is null or empty
     */
    public static String reverse(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("String cannot be null or empty.");
        }

        return new StringBuilder(text).reverse().toString();
    }

    /**
     * Counts the vowels in a string.
     *
     * @param text the input string
     * @return the number of vowels
     * @throws IllegalArgumentException if the string is null or empty
     */
    public static int countVowels(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("String cannot be null or empty.");
        }

        int count = 0;
        String vowels = "aeiouAEIOU";

        for (int i = 0; i < text.length(); i++) {
            if (vowels.indexOf(text.charAt(i)) != -1) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter a string: ");
            String text = scanner.nextLine();

            System.out.println("Uppercase: " + toUpperCase(text));
            System.out.println("Reversed: " + reverse(text));
            System.out.println("Number of vowels: " + countVowels(text));

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
