// Manager.java
public class Manager extends Employee {
    private String projectName;

    public Manager(int empId, String name, double salary, String department, String projectName) {
        super(empId, name, salary, department);
        this.projectName = projectName;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Project Name: " + projectName);
        System.out.println("---------------------------");
    }
}
