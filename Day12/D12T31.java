package Day12;

import java.util.ArrayList;

class Employee {

    private int employeeId;
    private String employeeName;

    Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }
}

class Project {

    private String projectName;
    private int duration;
    private String status;

    Project(String projectName, int duration, String status) {
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;
    }

    public String getProjectName() {
        return projectName;
    }

    public int getDuration() {
        return duration;
    }

    public String getStatus() {
        return status;
    }
}

class Team {

    private ArrayList<Employee> members = new ArrayList<>();

    void addEmployee(Employee emp) {

        for (Employee e : members) {
            if (e.getEmployeeId() == emp.getEmployeeId()) {
                System.out.println(emp.getEmployeeName()
                        + " is already allocated.");
                return;
            }
        }

        members.add(emp);
        System.out.println(emp.getEmployeeName()
                + " added successfully.");
    }

    public ArrayList<Employee> getMembers() {
        return members;
    }
}

class ProjectManager extends Employee {

    ProjectManager(int employeeId, String employeeName) {
        super(employeeId, employeeName);
    }

    void displayReport(Project project, Team team) {

        System.out.println("\nProject Allocation Report");
        System.out.println("Project Name : " + project.getProjectName());
        System.out.println("Duration     : "
                + project.getDuration() + " Months");
        System.out.println("Status       : " + project.getStatus());

        System.out.println("\nTeam Members:");

        for (Employee e : team.getMembers()) {
            System.out.println(e.getEmployeeId()
                    + " - " + e.getEmployeeName());
        }
    }
}

public class D12T31 {

    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Kishu");
        Employee e2 = new Employee(102, "Honey");
        Employee e3 = new Employee(103, "Ravi");

        Project project =
                new Project("Hospital Management System",
                        6, "In Progress");

        Team team = new Team();

        team.addEmployee(e1);
        team.addEmployee(e2);
        team.addEmployee(e3);

        // Duplicate Allocation
        team.addEmployee(e1);

        ProjectManager pm =
                new ProjectManager(201, "Manager");

        pm.displayReport(project, team);
    }
}