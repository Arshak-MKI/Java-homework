package system_desing;

/**
 * Represents a course with a private name, capacity limit, and enrolled {@link Student} list.
 */
public class Course {

  private String courseName;
  private int capacity;
  private final Student[] enrolledStudents;
  private int enrolledCount;

  /**
   * Creates a new course with the given name and maximum student capacity.
   *
   * @param courseName name of the course
   * @param capacity maximum number of students allowed in the course
   */
  public Course(String courseName, int capacity) {
    this.courseName = courseName;
    this.capacity = Math.max(0, capacity);
    this.enrolledStudents = new Student[this.capacity];
    this.enrolledCount = 0;
  }

  /**
   * Returns the course name.
   *
   * @return course name
   */
  public String getCourseName() {
    return courseName;
  }

  /**
   * Updates the course name.
   *
   * @param courseName new course name
   */
  public void setCourseName(String courseName) {
    this.courseName = courseName;
  }

  /**
   * Returns the maximum capacity of the course.
   *
   * @return maximum student capacity
   */
  public int getCapacity() {
    return capacity;
  }

  /**
   * Registers a student in this course if capacity allows and no student already has the same ID.
   *
   * @param student student attempting to enroll
   * @return {@code true} if enrolled successfully, {@code false} otherwise
   */
  boolean registerStudent(Student student) {
    if (student == null) {
      System.out.println("Cannot enroll a null student into " + courseName + ".");
      return false;
    }
    if (enrolledCount >= capacity) {
      System.out.println(
          "Course \"" + courseName + "\" is full. Cannot enroll " + student.getName() + ".");
      return false;
    }
    for (int i = 0; i < enrolledCount; i++) {
      if (enrolledStudents[i].getId() == student.getId()) {
        System.out.println(
            "Duplicate ID "
                + student.getId()
                + " in \""
                + courseName
                + "\". Cannot enroll "
                + student.getName()
                + ".");
        return false;
      }
    }
    enrolledStudents[enrolledCount] = student;
    enrolledCount++;
    System.out.println(
        student.getName() + " (ID: " + student.getId() + ") enrolled in \"" + courseName + "\".");
    return true;
  }

  /**
   * Prints all students currently enrolled in this course.
   */
  public void printEnrolledStudents() {
    System.out.println("=== Course: " + courseName + " (" + enrolledCount + "/" + capacity + ") ===");
    for (int i = 0; i < enrolledCount; i++) {
      System.out.println(" - " + enrolledStudents[i].getName() + " [ID: " + enrolledStudents[i].getId() + "]");
    }
  }
}
