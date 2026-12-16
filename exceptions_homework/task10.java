
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Counts the number of words in a file.
 */
public class Exceptions {

    /**
     * Counts words in the given file.
     *
     * @param fileName the name of the file
     * @return the number of words
     * @throws FileNotFoundException if the file cannot be opened
     */
    public static int countWords(String fileName)
            throws FileNotFoundException {

        File file = new File(fileName);
        Scanner scanner = new Scanner(file);

        int count = 0;

        while (scanner.hasNext()) {
            scanner.next();
            count++;
        }

        scanner.close();

        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter file name: ");
            String fileName = scanner.nextLine();

            int words = countWords(fileName);

            System.out.println("Number of words: " + words);

        } catch (FileNotFoundException e) {
            System.out.println("Error: File does not exist or cannot be opened.");
        }
    }
}
