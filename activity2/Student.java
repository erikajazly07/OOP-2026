package activity2;

public class Student {
    int studentId;
    String firstName;
    String midleName;
    String lastName;
    String gender;
    String email;
    
    int totalStudents = 0;

    public Student(){};
    public Student(int studentId, String firstName, String midleName, String lastName, String gender, String email) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.midleName = midleName;
        this.lastName = lastName;
        this.gender = gender;
        this.email = email;
        totalStudents++;        
    }
}
