package inheritance_homework;

/**
 * Demonstrates printing both parent and child messages using only one {@link Child} object.
 */
public class Task01InheritanceDemo {

  /**
   * Runs the first inheritance task.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {
    Child child = new Child();
    child.showBothMessages();
  }
}
