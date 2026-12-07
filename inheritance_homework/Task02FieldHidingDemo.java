package inheritance_homework;

/**
 * Demonstrates printing both superclass and subclass messages using only one {@link SubClass}
 * object.
 */
public class Task02FieldHidingDemo {

  /**
   * Runs the second inheritance task.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {
    SubClass subClass = new SubClass();
    subClass.printBothMessages();
  }
}
