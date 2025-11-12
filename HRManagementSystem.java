
// HRManagementSystem.java
import java.util.ArrayList;

public class HRManagementSystem {
    private ArrayList<Employee> employees;

    public HRManagementSystem() {
        employees = new ArrayList<>();
    }

    public void addEmployee(Employee emp) {
        employees.add(emp);
        System.out.println("✅ Employee added successfully!");
    }

    public void removeEmployee(int empId) {
        Employee empToRemove = null;
        for (Employee emp : employees) {
            if (emp.getEmpId() == empId) {
                empToRemove = emp;
                break;
            }
        }
        if (empToRemove != null) {
            employees.remove(empToRemove);
            System.out.println(" Employee removed successfully!");
        } else {
            System.out.println(" Employee not found!");
        }
    }

    public void showAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees to display.");
        } else {
            System.out.println("\n==== Employee Details ====");
            for (Employee emp : employees) {
                emp.displayInfo();
            }
        }
    }
}
