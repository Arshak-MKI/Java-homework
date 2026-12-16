
/**
 * First custom exception.
 */
class FirstException extends Exception {
    public FirstException(String message) {
        super(message);
    }
}

/**
 * Second custom exception.
 */
class SecondException extends Exception {
    public SecondException(String message) {
        super(message);
    }
}

/**
 * Third custom exception.
 */
class ThirdException extends Exception {
    public ThirdException(String message) {
        super(message);
    }
}

/**
 * Demonstrates custom exceptions.
 */
public class Exceptions {

    /**
     * Throws one of three custom exceptions.
     *
     * @param number determines which exception to throw
     * @throws FirstException if number is 1
     * @throws SecondException if number is 2
     * @throws ThirdException if number is 3
     */
    public static void checkNumber(int number)
            throws FirstException, SecondException, ThirdException {

        if (number == 1) {
            throw new FirstException("First exception occurred.");
        } else if (number == 2) {
            throw new SecondException("Second exception occurred.");
        } else if (number == 3) {
            throw new ThirdException("Third exception occurred.");
        }
    }

    public static void main(String[] args) {

        try {
            checkNumber(2);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
