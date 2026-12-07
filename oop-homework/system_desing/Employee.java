package system_desing;

/**
 * Represents an employee with overloaded constructors chained via {@code this(...)}.
 */
public class Employee {

  private static final double DEFAULT_SALARY = 1000.0;

  private String name;
  private double salary;

  /**
   * Creates an employee with the given name and salary.
   *
   * @param name employee name
   * @param salary monthly or annual salary
   */
  public Employee(String name, double salary) {
    this.name = name;
    this.salary = salary;
  }

  /**
   * Creates an employee with only a name, delegating to {@link #Employee(String, double)} with a
   * default salary.
   *
   * @param name employee name
   */
  public Employee(String name) {
    this(name, DEFAULT_SALARY);
  }

  /**
   * Returns the employee's name.
   *
   * @return employee name
   */
  public String getName() {
    return name;
  }

  /**
   * Returns the employee's salary.
   *
   * @return employee salary
   */
  public double getSalary() {
    return salary;
  }

  /**
   * Prints formatted details of this employee.
   */
  public void printInfo() {
    System.out.println("Employee: " + name + " | Salary: $" + salary);
  }
}
