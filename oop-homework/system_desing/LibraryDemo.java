package system_desing;

/**
 * Demonstrates creating 5 real-world {@link Book} objects and adding 3 books to each of two {@link
 * Library} instances.
 */
public class LibraryDemo {

  /**
   * Runs the library and book demonstration.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {
    Book book1 = new Book("Clean Code", "Robert C. Martin", 39.99);
    Book book2 = new Book("Effective Java", "Joshua Bloch", 45.50);
    Book book3 = new Book("Designing Data-Intensive Applications", "Martin Kleppmann", 49.00);
    Book book4 = new Book("The Pragmatic Programmer", "Andrew Hunt", 42.00);
    Book book5 = new Book("Introduction to Algorithms", "Thomas H. Cormen", 75.00);

    Library centralLibrary = new Library("Central City Library", 5);
    Library universityLibrary = new Library("University CS Library", 5);

    centralLibrary.addBook(book1);
    centralLibrary.addBook(book2);
    centralLibrary.addBook(book3);

    universityLibrary.addBook(book3);
    universityLibrary.addBook(book4);
    universityLibrary.addBook(book5);

    centralLibrary.showBooks();
    System.out.println();
    universityLibrary.showBooks();
  }
}
