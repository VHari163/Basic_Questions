
import java.util.Scanner;

// Abstract parent class
abstract class LeaveManagement {

    private int employeeId;
    private String employeeName;
    private int leaveTaken;

    // Constructor
    LeaveManagement(int employeeId, String employeeName, int leaveTaken) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.leaveTaken = leaveTaken;
    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getLeaveTaken() {
        return leaveTaken;
    }

    // Abstract method
    public abstract int calculateLeaveBalance();

    // Concrete method
    public void displayLeaveDetails() {

        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Leave Taken   : " + leaveTaken);
    }
}

// Child class 1
class PermanentEmployee extends LeaveManagement {

    private int annualLeave = 24;

    PermanentEmployee(int id, String name, int leaveTaken) {
        super(id, name, leaveTaken);
    }

    // Method overriding
    @Override
    public int calculateLeaveBalance() {
        return annualLeave - getLeaveTaken();
    }

    @Override
    public void displayLeaveDetails() {

        System.out.println("\n----- PERMANENT EMPLOYEE -----");

        super.displayLeaveDetails();

        System.out.println("Annual Leave   : " + annualLeave);
        System.out.println("Remaining Leave: " + calculateLeaveBalance());
    }
}

// Child class 2
class ContractEmployee extends LeaveManagement {

    private int annualLeave = 12;

    ContractEmployee(int id, String name, int leaveTaken) {
        super(id, name, leaveTaken);
    }

    // Method overriding
    @Override
    public int calculateLeaveBalance() {
        return annualLeave - getLeaveTaken();
    }

    @Override
    public void displayLeaveDetails() {

        System.out.println("\n----- CONTRACT EMPLOYEE -----");

        super.displayLeaveDetails();

        System.out.println("Annual Leave   : " + annualLeave);
        System.out.println("Remaining Leave: " + calculateLeaveBalance());
    }
}

// Main class
public class EmployeeLeaveManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Parent class references
        LeaveManagement[] employees = new LeaveManagement[2];

        // Permanent employee
        System.out.println("Enter Permanent Employee Details");

        System.out.print("Employee ID: ");
        int permanentId = sc.nextInt();
        sc.nextLine();

        System.out.print("Employee Name: ");
        String permanentName = sc.nextLine();

        System.out.print("Leave Taken: ");
        int permanentLeave = sc.nextInt();

        if (permanentLeave < 0 || permanentLeave > 24) {
            System.out.println("Invalid leave taken! Maximum is 24 days.");
            sc.close();
            return;
        }

        employees[0] = new PermanentEmployee(
                permanentId, permanentName, permanentLeave);

        // Contract employee
        System.out.println("\nEnter Contract Employee Details");

        System.out.print("Employee ID: ");
        int contractId = sc.nextInt();
        sc.nextLine();

        System.out.print("Employee Name: ");
        String contractName = sc.nextLine();

        System.out.print("Leave Taken: ");
        int contractLeave = sc.nextInt();

        if (contractLeave < 0 || contractLeave > 12) {
            System.out.println("Invalid leave taken! Maximum is 12 days.");
            sc.close();
            return;
        }

        employees[1] = new ContractEmployee(
                contractId, contractName, contractLeave);

        // Display leave reports
        System.out.println("\n========== EMPLOYEE LEAVE REPORT ==========");

        for (int i = 0; i < employees.length; i++) {
            employees[i].displayLeaveDetails();
        }

        sc.close();
    }
}
