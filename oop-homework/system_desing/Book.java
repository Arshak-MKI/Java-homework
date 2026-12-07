package system_desing;

/**
 * Represents a book with private title, author, and price fields.
 */
public class Book {

  private String title;
  private String author;
  private double price;

  /**
   * Creates a new {@code Book} instance with the specified details.
   *
   * @param title book title
   * @param author book author
   * @param price book price in currency units
   */
  public Book(String title, String author, double price) {
    this.title = title;
    this.author = author;
    this.price = price;
  }

  /**
   * Returns the book title.
   *
   * @return title of the book
   */
  public String getTitle() {
    return title;
  }

  /**
   * Updates the book title.
   *
   * @param title new title of the book
   */
  public void setTitle(String title) {
    this.title = title;
  }

  /**
   * Returns the book author.
   *
   * @return author of the book
   */
  public String getAuthor() {
    return author;
  }

  /**
   * Updates the book author.
   *
   * @param author new author of the book
   */
  public void setAuthor(String author) {
    this.author = author;
  }

  /**
   * Returns the book price.
   *
   * @return price of the book
   */
  public double getPrice() {
    return price;
  }

  /**
   * Updates the book price if the value is non-negative.
   *
   * @param price new price of the book
   */
  public void setPrice(double price) {
    if (price >= 0) {
      this.price = price;
    }
  }

  @Override
  public String toString() {
    return "\"" + title + "\" by " + author + " ($" + price + ")";
  }
}
