package activity2;

public class Course {
    // Instance Fields
    private String courseCode;
    private String courseTitle;
    private Student[] enrolledStudents;
    private int enrollmentCount = 0;

    // Static Field
    private static String schoolName = "My University";

    public Course(String courseCode, String courseTitle) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.enrolledStudents = new Student[50];
    }

    public void enrollStudent(Student student) {
        if (enrollmentCount < enrolledStudents.length) {
            enrolledStudents[enrollmentCount] = student;
            enrollmentCount++;
        } else {
            System.out.println("Course is full!");
        }
    }

    public void displayCourseInfo() {
        System.out.println("School: " + schoolName);
        System.out.println("Course: " + courseCode + " - " + courseTitle);
        System.out.println("Enrolled Students:");
        for (int i = 0; i < enrollmentCount; i++) {
            System.out.println("- " + enrolledStudents[i].getTotalStudents()); 
        }
    }

    public static String getSchoolName() {
        return schoolName;
    }
}