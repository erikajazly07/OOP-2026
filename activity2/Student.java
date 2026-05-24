package activity2;

public class Student {
    // Instance Fields 
    private int studentId;
    private String firstName;
    private String middleName;
    private String lastName;
    private String gender;
    private String email;

    // Static Field 
    private static int totalStudents = 0;

    // Constructor
    public Student(int studentId, String firstName, String middleName, String lastName, String gender, String email) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.gender = gender;
        this.email = email;
        
        // Increment the static counter
        totalStudents++;
    }

    public void displayStudentInfo() {
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + firstName + " " + middleName + " " + lastName);
        System.out.println("Gender: " + gender);
        System.out.println("Email: " + email);
        System.out.println("---------------------------");
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}