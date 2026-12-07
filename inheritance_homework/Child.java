package inheritance_homework;

/**
 * Subclass inheriting from {@link Parent} and overriding {@link #showMessage()}.
 */
public class Child extends Parent {

  /**
   * Prints a greeting from the child class.
   */
  @Override
  public void showMessage() {
    System.out.println("Hello Child class");
  }

  /**
   * Prints both the child message and the parent message using a single {@link Child} instance.
   */
  public void showBothMessages() {
    this.showMessage();
    super.showMessage();
  }
}
