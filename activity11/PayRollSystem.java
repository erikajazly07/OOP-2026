package activity11;

import java.util.ArrayList;
import java.util.Scanner;

public class PayRollSystem {
    public static void main(String[] args) {
        ArrayList<Employee> employees = FileHandler.loadEmployees();
        Scanner input = new Scanner(System.in);
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n--- Payroll Menu ---");
            System.out.println("1. Add Employee\n2. View All\n3. Save Records\n4. Exit");
            System.out.print("Select: ");
            choice = input.nextInt();
            input.nextLine(); 

            if (choice == 1) {
                System.out.print("Name: "); String n = input.nextLine();
                System.out.print("ID: "); String id = input.nextLine();
                System.out.print("Type (1-Salaried, 2-Hourly): ");
                int t = input.nextInt();
                if (t == 1) {
                    System.out.print("Salary: "); double s = input.nextDouble();
                    System.out.print("Bonus: "); double b = input.nextDouble();
                    employees.add(new SalariedEmployee(n, id, s, b));
                } else {
                    System.out.print("Hours: "); int h = input.nextInt();
                    System.out.print("Rate: "); double r = input.nextDouble();
                    employees.add(new HourlyEmployee(n, id, h, r));
                }
            } else if (choice == 2) {
                for (Employee e : employees) {
                    System.out.println(e + " | Earnings: $" + e.calculateEarnings());
                }
            } else if (choice == 3) {
                FileHandler.saveEmployees(employees);
                System.out.println("Saved to employees.json");
            }
        }
    }
}