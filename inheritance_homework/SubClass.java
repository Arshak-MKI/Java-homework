package inheritance_homework;

/**
 * Subclass inheriting from {@link SuperClass} and declaring its own {@code message} field.
 */
public class SubClass extends SuperClass {

  String message = "Hello SubClass class";

  /**
   * Prints both the subclass message and the superclass message using this single instance.
   */
  public void printBothMessages() {
    System.out.println(this.message);
    System.out.println(super.message);
  }
}
