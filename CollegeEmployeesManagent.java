
import java.util.Scanner;

// Parent class
class Employee {

    private int employee_ID;
    private String name;
    private String department;

    public Employee(int employee_ID, String name, String department) {

        this.employee_ID = employee_ID;
        this.name = name;
        this.department = department;
    }

    public int getEmployee_ID() {
        return employee_ID;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    // Method to calculate salary
    public double calculateSalary() {
        return 0;
    }

    // Display employee details
    public void displayDetails() {

        System.out.println("Employee ID : " + employee_ID);
        System.out.println("Name        : " + name);
        System.out.println("Department  : " + department);
    }
}

// Child class 1
class TeachingStaff extends Employee {

    private String Subject;
    private int teachingHour;

    public TeachingStaff(int id, String name, String department,
                         String Subject, int teachingHour) {

        super(id, name, department);

        this.Subject = Subject;
        this.teachingHour = teachingHour;
    }

    @Override
    public double calculateSalary() {

        return teachingHour * 500;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n======= TEACHING STAFF DETAILS =======");

        super.displayDetails();

        System.out.println("Subject        : " + Subject);
        System.out.println("Teaching Hours : " + teachingHour);
        System.out.println("Salary         : Rs. " + calculateSalary());

        System.out.println("======================================");
    }
}

// Child class 2
class NonTeachingStaff extends Employee {

    private String job_role;
    private int workingHours;

    public NonTeachingStaff(int id, String name, String department,
                            String job_role, int workingHours) {

        super(id, name, department);

        this.job_role = job_role;
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {

        return workingHours * 300;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n===== NON-TEACHING STAFF DETAILS =====");

        super.displayDetails();

        System.out.println("Job Role      : " + job_role);
        System.out.println("Working Hours : " + workingHours);
        System.out.println("Salary        : Rs. " + calculateSalary());

        System.out.println("======================================");
    }
}

public class CollegeEmployeesManagent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee employees[] = new Employee[2];

        // Teaching staff details
        System.out.println("Enter Teaching Staff Details");

        System.out.print("Employee ID: ");
        int tid = sc.nextInt();

        sc.nextLine();

        System.out.print("Name: ");
        String tname = sc.nextLine();

        System.out.print("Department: ");
        String tdepartment = sc.nextLine();

        System.out.print("Subject: ");
        String subject = sc.nextLine();

        System.out.print("Teaching Hours: ");
        int thours = sc.nextInt();

        employees[0] = new TeachingStaff(
            tid, tname, tdepartment, subject, thours
        );

        // Non-teaching staff details
        System.out.println("\nEnter Non-Teaching Staff Details");

        System.out.print("Employee ID: ");
        int nid = sc.nextInt();

        sc.nextLine();

        System.out.print("Name: ");
        String nname = sc.nextLine();

        System.out.print("Department: ");
        String ndepartment = sc.nextLine();

        System.out.print("Job Role: ");
        String role = sc.nextLine();

        System.out.print("Working Hours: ");
        int nhours = sc.nextInt();

        employees[1] = new NonTeachingStaff(
            nid, nname, ndepartment, role, nhours
        );

        // Display all employee details
        System.out.println("\n========== EMPLOYEE REPORT ==========");

        for (int i = 0; i < employees.length; i++) {

            employees[i].displayDetails();
        }

        sc.close();
    }
}
