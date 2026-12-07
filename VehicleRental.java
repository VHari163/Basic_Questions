
import java.util.Scanner;

// Parent class
class Vehicle {

    private String vehicleNumber;
    private String brand;
    private double rentalPrice;

    // Parent constructor
    public Vehicle(String vehicleNumber, String brand, double rentalPrice) {

        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentalPrice = rentalPrice;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getBrand() {
        return brand;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    // Common display method
    public void displayDetails() {

        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Brand          : " + brand);
        System.out.println("Price Per Day  : Rs. " + rentalPrice);
    }

    // Common rental calculation method
    public double calculateRental(int days) {
        return rentalPrice * days;
    }
}

// Child class 1
class Car extends Vehicle {

    private int seatingCapacity;

    public Car(String number, String brand, double price, int seatingCapacity) {

        super(number, brand, price);

        this.seatingCapacity = seatingCapacity;
    }

    @Override
    public double calculateRental(int days) {

        return (getRentalPrice() * days) + 500;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n========== CAR DETAILS ==========");

        super.displayDetails();

        System.out.println("Seating Capacity : " + seatingCapacity);
    }
}

// Child class 2
class Bike extends Vehicle {

    private int engineCC;

    public Bike(String number, String brand, double price, int engineCC) {

        super(number, brand, price);

        this.engineCC = engineCC;
    }

    @Override
    public double calculateRental(int days) {

        return (getRentalPrice() * days) + 100;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n========== BIKE DETAILS ==========");

        super.displayDetails();

        System.out.println("Engine CC       : " + engineCC);
    }
}

// Child class 3
class Bus extends Vehicle {

    private int seatingCapacity;

    public Bus(String number, String brand, double price, int seatingCapacity) {

        super(number, brand, price);

        this.seatingCapacity = seatingCapacity;
    }

    @Override
    public double calculateRental(int days) {

        return (getRentalPrice() * days) + 1000;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n========== BUS DETAILS ==========");

        super.displayDetails();

        System.out.println("Seating Capacity : " + seatingCapacity);
    }
}

public class VehicleRental {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vehicle vehicles[] = new Vehicle[3];

        int days[] = new int[3];

        // Car details
        System.out.println("Enter Car Details");

        System.out.print("Vehicle Number: ");
        String carNumber = sc.nextLine();

        System.out.print("Brand: ");
        String carBrand = sc.nextLine();

        System.out.print("Rental Price Per Day: ");
        double carPrice = sc.nextDouble();

        System.out.print("Seating Capacity: ");
        int carSeats = sc.nextInt();

        System.out.print("Rental Days: ");
        days[0] = sc.nextInt();

        vehicles[0] = new Car(carNumber, carBrand, carPrice, carSeats);

        sc.nextLine();

        // Bike details
        System.out.println("\nEnter Bike Details");

        System.out.print("Vehicle Number: ");
        String bikeNumber = sc.nextLine();

        System.out.print("Brand: ");
        String bikeBrand = sc.nextLine();

        System.out.print("Rental Price Per Day: ");
        double bikePrice = sc.nextDouble();

        System.out.print("Engine CC: ");
        int engineCC = sc.nextInt();

        System.out.print("Rental Days: ");
        days[1] = sc.nextInt();

        vehicles[1] = new Bike(bikeNumber, bikeBrand, bikePrice, engineCC);

        sc.nextLine();

        // Bus details
        System.out.println("\nEnter Bus Details");

        System.out.print("Vehicle Number: ");
        String busNumber = sc.nextLine();

        System.out.print("Brand: ");
        String busBrand = sc.nextLine();

        System.out.print("Rental Price Per Day: ");
        double busPrice = sc.nextDouble();

        System.out.print("Seating Capacity: ");
        int busSeats = sc.nextInt();

        System.out.print("Rental Days: ");
        days[2] = sc.nextInt();

        vehicles[2] = new Bus(busNumber, busBrand, busPrice, busSeats);

        // Display all vehicle details
        System.out.println("\n========== VEHICLE RENTAL REPORT ==========");

        for (int i = 0; i < vehicles.length; i++) {

            vehicles[i].displayDetails();

            System.out.println("Rental Days    : " + days[i]);

            System.out.println("Total Rental   : Rs. "
                    + vehicles[i].calculateRental(days[i]));
        }

        sc.close();
    }
}
