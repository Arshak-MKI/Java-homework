
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Reads and prints the contents of a file.
 */
public class Exceptions {

    /**
     * Reads the contents of the given file.
     *
     * @param fileName the name of the file
     * @throws FileNotFoundException if the file does not exist
     */
    public static void readFile(String fileName) throws FileNotFoundException {
        File file = new File(fileName);

        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {
            System.out.println(scanner.nextLine());
        }

        scanner.close();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter file name: ");
            String fileName = scanner.nextLine();

            readFile(fileName);

        } catch (FileNotFoundException e) {
            System.out.println("Error: File does not exist or cannot be opened.");
        }
    }
}
