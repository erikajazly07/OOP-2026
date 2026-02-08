package activity2;

public class Main {
    public static void main(String[] args) {
    


        Student studentName1 = new Student(1, "John", "A.", "Doe", "Male", "john.doe@example.com");
        Student studentName2 = new Student(2, "Jane", "B.", "Smith", "Female", "jane.smith@example.com");
        Student studentName3 = new Student(3, "Bob", "C.", "Johnson", "Male", "bob.johnson@example.com");

        Student[] students = { studentName1, studentName2, studentName3 };
        System.out.println("Total Students: " + students.length);
    }
}