package activity2;

public class Course {
    String courseCode;
    String courseTitle;
    Student[] enrolledStudents;
    int enrollmentCount = 0;

    public Course(){};
    public Course(String courseCode, String courseTitle, int enrolledStudents) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.enrolledStudents = new Student[50];
        enrollmentCount++;
    }
}
