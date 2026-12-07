
import java.util.Scanner;

abstract class Insurance {

    private int policyId;
    private String customerName;

    Insurance(int policyId, String customerName) {
        this.policyId = policyId;
        this.customerName = customerName;
    }

    public int getPolicyId() {
        return policyId;
    }

    public String getCustomerName() {
        return customerName;
    }

    // Abstract method
    abstract double calculatePremium();

    // Common method
    public void displayDetails() {
        System.out.println("Policy ID     : " + policyId);
        System.out.println("Customer Name : " + customerName);
    }

    public void displayReport() {
        displayDetails();
        System.out.printf("Premium       : Rs.%.2f%n", calculatePremium());
    }
}

// Car Insurance
class CarInsurance extends Insurance {

    private String carModel;
    private double vehicleValue;

    CarInsurance(int policyId, String customerName,
                 String carModel, double vehicleValue) {

        super(policyId, customerName);

        this.carModel = carModel;
        this.vehicleValue = vehicleValue;
    }

    @Override
    double calculatePremium() {
        return vehicleValue * 0.05;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Insurance Type: Car Insurance");
        System.out.println("Car Model     : " + carModel);
        System.out.println("Vehicle Value : Rs." + vehicleValue);
    }
}

// Bike Insurance
class BikeInsurance extends Insurance {

    private String bikeModel;
    private double vehicleValue;

    BikeInsurance(int policyId, String customerName,
                  String bikeModel, double vehicleValue) {

        super(policyId, customerName);

        this.bikeModel = bikeModel;
        this.vehicleValue = vehicleValue;
    }

    @Override
    double calculatePremium() {
        return vehicleValue * 0.03;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Insurance Type: Bike Insurance");
        System.out.println("Bike Model    : " + bikeModel);
        System.out.println("Vehicle Value : Rs." + vehicleValue);
    }
}

// Health Insurance
class HealthInsurance extends Insurance {

    private double coverageAmount;

    HealthInsurance(int policyId, String customerName,
                    double coverageAmount) {

        super(policyId, customerName);

        this.coverageAmount = coverageAmount;
    }

    @Override
    double calculatePremium() {
        return coverageAmount * 0.02;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Insurance Type: Health Insurance");
        System.out.println("Coverage      : Rs." + coverageAmount);
    }
}

public class VehicleInsuranceManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Insurance[] policies = new Insurance[3];

        // Car Insurance
        System.out.println("Enter Car Insurance Details");

        System.out.print("Policy ID: ");
        int carId = sc.nextInt();
        sc.nextLine();

        System.out.print("Customer Name: ");
        String carCustomer = sc.nextLine();

        System.out.print("Car Model: ");
        String carModel = sc.nextLine();

        System.out.print("Vehicle Value: ");
        double carValue = sc.nextDouble();

        policies[0] = new CarInsurance(
            carId, carCustomer, carModel, carValue
        );

        // Bike Insurance
        System.out.println("\nEnter Bike Insurance Details");

        System.out.print("Policy ID: ");
        int bikeId = sc.nextInt();
        sc.nextLine();

        System.out.print("Customer Name: ");
        String bikeCustomer = sc.nextLine();

        System.out.print("Bike Model: ");
        String bikeModel = sc.nextLine();

        System.out.print("Vehicle Value: ");
        double bikeValue = sc.nextDouble();

        policies[1] = new BikeInsurance(
            bikeId, bikeCustomer, bikeModel, bikeValue
        );

        // Health Insurance
        System.out.println("\nEnter Health Insurance Details");

        System.out.print("Policy ID: ");
        int healthId = sc.nextInt();
        sc.nextLine();

        System.out.print("Customer Name: ");
        String healthCustomer = sc.nextLine();

        System.out.print("Coverage Amount: ");
        double coverage = sc.nextDouble();

        policies[2] = new HealthInsurance(
            healthId, healthCustomer, coverage
        );

        // Display Insurance Reports
        System.out.println("\n========== INSURANCE REPORTS ==========");

        for (Insurance policy : policies) {

            System.out.println("\n--------------------------------");

            policy.displayReport();
        }

        System.out.println("\n======================================");

        sc.close();
    }
}
