package system_desing;

/**
 * Represents a library containing a fixed-capacity array of {@link Book} objects.
 */
public class Library {

  protected String libraryName;
  private final Book[] books;
  private int bookCount;

  /**
   * Creates a library with the given name and capacity.
   *
   * @param libraryName name of the library
   * @param capacity maximum number of books the library can store
   */
  public Library(String libraryName, int capacity) {
    this.libraryName = libraryName;
    this.books = new Book[Math.max(0, capacity)];
    this.bookCount = 0;
  }

  /**
   * Adds a book to the library if capacity has not been reached.
   *
   * @param book book to add
   * @return {@code true} if added successfully, {@code false} if full or {@code null}
   */
  public boolean addBook(Book book) {
    if (book == null || bookCount >= books.length) {
      return false;
    }
    books[bookCount] = book;
    bookCount++;
    return true;
  }

  /**
   * Prints all books currently stored in this library (package-private default access).
   */
  void showBooks() {
    System.out.println("=== " + libraryName + " ===");
    if (bookCount == 0) {
      System.out.println("No books in library.");
      return;
    }
    for (int i = 0; i < bookCount; i++) {
      System.out.println((i + 1) + ". " + books[i]);
    }
  }
}
