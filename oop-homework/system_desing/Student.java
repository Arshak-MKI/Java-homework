package system_desing;

/**
 * Represents a student with a private name and ID who can enroll in a {@link Course}.
 */
public class Student {

  private String name;
  private int id;

  /**
   * Creates a student with the specified name and ID.
   *
   * @param name student's full name
   * @param id unique student identifier
   */
  public Student(String name, int id) {
    this.name = name;
    this.id = id;
  }

  /**
   * Returns the student's name.
   *
   * @return student name
   */
  public String getName() {
    return name;
  }

  /**
   * Updates the student's name.
   *
   * @param name new student name
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Returns the student's ID.
   *
   * @return student ID
   */
  public int getId() {
    return id;
  }

  /**
   * Updates the student's ID.
   *
   * @param id new student ID
   */
  public void setId(int id) {
    this.id = id;
  }

  /**
   * Enrolls this student into the given course.
   *
   * @param course target {@link Course}
   */
  public void enroll(Course course) {
    if (course == null) {
      System.out.println(name + " cannot enroll in a null course.");
      return;
    }
    course.registerStudent(this);
  }
}
