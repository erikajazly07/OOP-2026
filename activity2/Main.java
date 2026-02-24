package activity2;

public class Main {
    public static void main(String[] args) {
        // 1. Demonstrate Student class
        System.out.println("Initial Student Count: " + Student.getTotalStudents());

        Student s1 = new Student(101, "Alice", "Joy", "Smith", "Female", "alice@univ.edu");
        Student s2 = new Student(102, "Bob", "Ray", "Jones", "Male", "bob@univ.edu");
        Student s3 = new Student(103, "Charlie", "Lee", "Brown", "Non-Binary", "charlie@univ.edu");

        System.out.println("Student Count after creation: " + Student.getTotalStudents());
        System.out.println("\n--- Individual Student Info ---");
        s1.displayStudentInfo();

        // 2. Demonstrate Course class
        System.out.println("University Name: " + Course.getSchoolName());

        Course javaCourse = new Course("CS101", "Introduction to Programming");
        javaCourse.enrollStudent(s1);
        javaCourse.enrollStudent(s2);

        System.out.println("\n--- Course Details ---");
        javaCourse.displayCourseInfo();
    }
}