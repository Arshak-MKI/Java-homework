package system_desing;

/**
 * Demonstrates creating {@link Employee} objects using multiple overloaded constructors.
 */
public class EmployeeDemo {

  /**
   * Runs the employee constructor chaining demonstration.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {
    Employee emp1 = new Employee("Suren", 2500.0);
    Employee emp2 = new Employee("Tatev");
    Employee emp3 = new Employee("Gor", 3200.0);
    Employee emp4 = new Employee("Meline");

    emp1.printInfo();
    emp2.printInfo();
    emp3.printInfo();
    emp4.printInfo();
  }
}
