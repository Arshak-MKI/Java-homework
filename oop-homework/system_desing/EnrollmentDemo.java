package system_desing;

/**
 * Demonstrates creating 6 students and enrolling them into 2 courses while enforcing unique IDs
 * per course.
 */
public class EnrollmentDemo {

  /**
   * Runs the student course enrollment scenario.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {
    Student s1 = new Student("Aram", 101);
    Student s2 = new Student("Mariam", 102);
    Student s3 = new Student("Narek", 103);
    Student s4 = new Student("Lilit", 104);
    Student s5 = new Student("Davit", 101); // Same ID as Aram to test duplicate ID check
    Student s6 = new Student("Ani", 105);

    Course oopCourse = new Course("Object-Oriented Programming", 4);
    Course dbCourse = new Course("Database Systems", 4);

    s1.enroll(oopCourse);
    s2.enroll(oopCourse);
    s3.enroll(oopCourse);
    s5.enroll(oopCourse); // Rejected in oopCourse because ID 101 is already used

    s5.enroll(dbCourse); // Allowed in dbCourse because ID 101 is not yet in dbCourse
    s4.enroll(dbCourse);
    s6.enroll(dbCourse);
    s1.enroll(dbCourse);

    System.out.println();
    oopCourse.printEnrolledStudents();
    System.out.println();
    dbCourse.printEnrolledStudents();
  }
}
