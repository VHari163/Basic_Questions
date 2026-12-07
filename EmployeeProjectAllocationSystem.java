
import java.util.ArrayList;
import java.util.Scanner;

// Parent class
class Employee {

    private int employeeId;
    private String employeeName;
    private String department;

    Employee(int employeeId, String employeeName, String department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void displayDetails() {
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Department    : " + department);
    }
}

// Child class
class ProjectManager extends Employee {

    private String managerLevel;

    ProjectManager(int employeeId, String employeeName,
                   String department, String managerLevel) {

        super(employeeId, employeeName, department);
        this.managerLevel = managerLevel;
    }

    public String getManagerLevel() {
        return managerLevel;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Manager Level : " + managerLevel);
    }
}

// Team class
class Team {

    private String teamName;

    private ArrayList<Employee> teamMembers;

    Team(String teamName) {
        this.teamName = teamName;
        teamMembers = new ArrayList<>();
    }

    public boolean addEmployee(Employee employee) {

        // Check duplicate employee
        for (Employee member : teamMembers) {

            if (member.getEmployeeId() == employee.getEmployeeId()) {
                System.out.println("Employee already allocated!");
                return false;
            }
        }

        teamMembers.add(employee);

        System.out.println(employee.getEmployeeName()
                           + " allocated successfully.");

        return true;
    }

    public void displayTeamMembers() {

        System.out.println("\nTeam Name: " + teamName);

        if (teamMembers.isEmpty()) {
            System.out.println("No employees allocated.");
            return;
        }

        for (Employee employee : teamMembers) {
            System.out.println(
                employee.getEmployeeId() + " - "
                + employee.getEmployeeName() + " - "
                + employee.getDepartment()
            );
        }
    }

    public int getTeamSize() {
        return teamMembers.size();
    }
}

// Project class
class Project {

    private int projectId;
    private String projectName;
    private int duration;
    private String status;

    private Team team;
    private ProjectManager projectManager;

    Project(int projectId, String projectName, int duration,
            String status, Team team, ProjectManager projectManager) {

        this.projectId = projectId;
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;
        this.team = team;
        this.projectManager = projectManager;
    }

    public void assignEmployee(Employee employee) {
        team.addEmployee(employee);
    }

    public void displayProjectReport() {

        System.out.println("\n========== PROJECT REPORT ==========");

        System.out.println("Project ID       : " + projectId);
        System.out.println("Project Name     : " + projectName);
        System.out.println("Duration         : " + duration + " months");
        System.out.println("Project Status   : " + status);

        System.out.println("\nProject Manager:");

        projectManager.displayDetails();

        System.out.println("\nTeam Members:");

        team.displayTeamMembers();

        System.out.println("\nTotal Team Members: " + team.getTeamSize());

        System.out.println("====================================");
    }
}

// Main class
public class EmployeeProjectAllocationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating project manager
        ProjectManager manager = new ProjectManager(
            101, "Hari", "IT", "Senior Manager"
        );

        // Creating team
        Team team = new Team("Development Team");

        // Creating project
        Project project = new Project(
            501,
            "Online Shopping Application",
            6,
            "In Progress",
            team,
            manager
        );

        // Creating employees
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(201, "Ravi", "Java Development"));
        employees.add(new Employee(202, "Priya", "Frontend Development"));
        employees.add(new Employee(203, "Kumar", "Database"));
        employees.add(new Employee(204, "Shahida", "Testing"));

        int choice;

        do {

            System.out.println("\n===== PROJECT ALLOCATION MENU =====");
            System.out.println("1. Display Available Employees");
            System.out.println("2. Assign Employee to Project");
            System.out.println("3. Display Project Report");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nAvailable Employees:");

                    for (Employee employee : employees) {
                        employee.displayDetails();
                        System.out.println("-------------------");
                    }

                    break;

                case 2:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    Employee selectedEmployee = null;

                    for (Employee employee : employees) {

                        if (employee.getEmployeeId() == id) {
                            selectedEmployee = employee;
                            break;
                        }
                    }

                    if (selectedEmployee != null) {
                        project.assignEmployee(selectedEmployee);
                    } else {
                        System.out.println("Employee ID not found!");
                    }

                    break;

                case 3:

                    project.displayProjectReport();

                    break;

                case 4:

                    System.out.println("Exiting Project Management System.");

                    break;

                default:

                    System.out.println("Invalid choice!");

            }

        } while (choice != 4);

        sc.close();
    }
}
