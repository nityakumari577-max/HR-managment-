
// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HRManagementSystem hrSystem = new HRManagementSystem();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== HR MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Employee");
            System.out.println("2. Add Manager");
            System.out.println("3. View All Employees");
            System.out.println("4. Remove Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    Employee emp = new Employee(id, name, salary, dept);
                    hrSystem.addEmployee(emp);
                    break;

                case 2:
                    System.out.print("Enter Manager ID: ");
                    int mid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String mname = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double msalary = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Department: ");
                    String mdept = sc.nextLine();
                    System.out.print("Enter Project Name: ");
                    String project = sc.nextLine();
                    Manager manager = new Manager(mid, mname, msalary, mdept, project);
                    hrSystem.addEmployee(manager);
                    break;

                case 3:
                    hrSystem.showAllEmployees();
                    break;

                case 4:
                    System.out.print("Enter Employee ID to remove: ");
                    int rid = sc.nextInt();
                    hrSystem.removeEmployee(rid);
                    break;

                case 5:
                    System.out.println("Exiting... 👋");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
