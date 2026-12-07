
import java.util.Scanner;

// Parent class
class DeliveryEmployee {

    private int employeeId;
    private String name;
    private double baseSalary;

    // Constructor
    DeliveryEmployee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    // Salary calculation method
    public double calculateSalary() {
        return baseSalary;
    }

    // Display employee details
    public void displayDetails() {
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Name        : " + name);
        System.out.println("Base Salary : Rs." + baseSalary);
    }
}

// Child class 1
class FullTimeDeliveryEmployee extends DeliveryEmployee {

    private double fixedAllowance = 3000;
    private double travelAllowance = 2000;

    // Constructor
    FullTimeDeliveryEmployee(int id, String name, double salary) {
        super(id, name, salary);
    }

    // Method overriding
    @Override
    public double calculateSalary() {
        return getBaseSalary() + fixedAllowance + travelAllowance;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n----- FULL-TIME EMPLOYEE -----");

        super.displayDetails();

        System.out.println("Fixed Allowance  : Rs." + fixedAllowance);
        System.out.println("Travel Allowance : Rs." + travelAllowance);
        System.out.println("Final Salary     : Rs." + calculateSalary());
    }
}

// Child class 2
class PartTimeDeliveryEmployee extends DeliveryEmployee {

    private int deliveriesCompleted;
    private double paymentPerDelivery = 30;

    // Constructor
    PartTimeDeliveryEmployee(int id, String name,
                             double salary, int deliveriesCompleted) {

        super(id, name, salary);

        this.deliveriesCompleted = deliveriesCompleted;
    }

    // Method overriding
    @Override
    public double calculateSalary() {
        return getBaseSalary() +
               (deliveriesCompleted * paymentPerDelivery);
    }

    @Override
    public void displayDetails() {

        System.out.println("\n----- PART-TIME EMPLOYEE -----");

        super.displayDetails();

        System.out.println("Deliveries Completed : " + deliveriesCompleted);
        System.out.println("Payment Per Delivery: Rs." + paymentPerDelivery);
        System.out.println("Delivery Earnings   : Rs."
                + (deliveriesCompleted * paymentPerDelivery));
        System.out.println("Final Salary         : Rs." + calculateSalary());
    }
}

// Main class
public class FoodDeliveryEmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DeliveryEmployee[] employees = new DeliveryEmployee[2];

        // Full-time employee input
        System.out.println("Enter Full-Time Employee Details");

        System.out.print("Employee ID: ");
        int fullId = sc.nextInt();
        sc.nextLine();

        System.out.print("Employee Name: ");
        String fullName = sc.nextLine();

        System.out.print("Base Salary: ");
        double fullSalary = sc.nextDouble();

        employees[0] = new FullTimeDeliveryEmployee(
                fullId, fullName, fullSalary);

        // Part-time employee input
        System.out.println("\nEnter Part-Time Employee Details");

        System.out.print("Employee ID: ");
        int partId = sc.nextInt();
        sc.nextLine();

        System.out.print("Employee Name: ");
        String partName = sc.nextLine();

        System.out.print("Base Salary: ");
        double partSalary = sc.nextDouble();

        System.out.print("Deliveries Completed: ");
        int deliveries = sc.nextInt();

        employees[1] = new PartTimeDeliveryEmployee(
                partId, partName, partSalary, deliveries);

        // Display salary reports
        System.out.println("\n========== EMPLOYEE SALARY REPORT ==========");

        for (int i = 0; i < employees.length; i++) {
            employees[i].displayDetails();
        }

        sc.close();
    }
}
