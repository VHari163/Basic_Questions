
import java.util.Scanner;

// Interface
interface VehicleControl {

    void start();

    void stop();

    void accelerate();
}

// Car Class
class Car implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Car engine started.");
    }

    @Override
    public void stop() {
        System.out.println("Car stopped using brakes.");
    }

    @Override
    public void accelerate() {
        System.out.println("Car speed increased using accelerator and gears.");
    }
}

// Bike Class
class Bike implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Bike started using self-start.");
    }

    @Override
    public void stop() {
        System.out.println("Bike stopped using hand and foot brakes.");
    }

    @Override
    public void accelerate() {
        System.out.println("Bike speed increased using throttle.");
    }
}

// Electric Scooter Class
class ElectricScooter implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Electric scooter motor activated.");
    }

    @Override
    public void stop() {
        System.out.println("Electric scooter stopped using electric brakes.");
    }

    @Override
    public void accelerate() {
        System.out.println("Electric scooter speed increased electronically.");
    }
}

// Main Class
public class VehicleControlSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        VehicleControl vehicle = null;

        System.out.println("===== VEHICLE CONTROL SYSTEM =====");
        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.println("3. Electric Scooter");

        System.out.print("Select Vehicle: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                vehicle = new Car();
                break;

            case 2:
                vehicle = new Bike();
                break;

            case 3:
                vehicle = new ElectricScooter();
                break;

            default:
                System.out.println("Invalid Vehicle Selection.");
                sc.close();
                return;
        }

        System.out.println("\n----- VEHICLE OPERATIONS -----");

        vehicle.start();
        vehicle.accelerate();
        vehicle.stop();

        sc.close();
    }
}
