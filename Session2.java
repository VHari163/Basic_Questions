
import java.util.Scanner;

public class Session2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SECTION 2: CONDITIONAL STATEMENTS AND SWITCH =====");
        System.out.println("1. Student Scholarship Eligibility");
        System.out.println("2. Online Delivery Charge");
        System.out.println("3. Vehicle Insurance Premium");
        System.out.println("4. Cinema Ticket Booking");
        System.out.println("5. Employee Performance Rating");

        System.out.print("\nEnter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            // Q1. Student Scholarship Eligibility
            case 1:

                System.out.print("Enter student marks: ");
                double marks = sc.nextDouble();

                System.out.print("Enter attendance percentage: ");
                double attendance = sc.nextDouble();

                System.out.print("Enter family annual income: ");
                double income = sc.nextDouble();

                if (marks < 0 || marks > 100 ||
                        attendance < 0 || attendance > 100 || income < 0) {

                    System.out.println("Invalid Input");

                } else if (marks >= 80 && attendance >= 75 && income <= 250000) {

                    System.out.println("Eligible for Scholarship");

                } else {

                    System.out.println("Not Eligible for Scholarship");

                }

                break;

            // Q2. Online Delivery Charge
            case 2:

                System.out.print("Enter order amount: ");
                double orderAmount = sc.nextDouble();

                System.out.print("Enter delivery distance in km: ");
                double distance = sc.nextDouble();

                System.out.print("Are you a member? (yes/no): ");
                String membership = sc.next();

                double deliveryCharge = 0;

                if (orderAmount < 0 || distance < 0) {

                    System.out.println("Invalid Input");

                } else if (!membership.equalsIgnoreCase("yes") &&
                        !membership.equalsIgnoreCase("no")) {

                    System.out.println("Invalid Membership");

                } else {

                    if (distance <= 5) {
                        deliveryCharge = 30;
                    } else if (distance <= 10) {
                        deliveryCharge = 50;
                    } else {
                        deliveryCharge = 80;
                    }

                    if (orderAmount >= 500) {
                        deliveryCharge = 0;
                    }

                    if (membership.equalsIgnoreCase("yes")) {
                        deliveryCharge = 0;
                    }

                    System.out.println("Delivery Charge: Rs." + deliveryCharge);
                    System.out.println("Total Amount: Rs." +
                            (orderAmount + deliveryCharge));
                }

                break;

            // Q3. Vehicle Insurance Premium
            case 3:

                System.out.println("1. Two Wheeler");
                System.out.println("2. Four Wheeler");

                System.out.print("Select vehicle type: ");
                int vehicle = sc.nextInt();

                System.out.print("Enter vehicle age in years: ");
                int vehicleAge = sc.nextInt();

                System.out.print("Enter engine capacity in CC: ");
                int cc = sc.nextInt();

                double premium = 0;

                if (vehicleAge < 0 || cc <= 0) {

                    System.out.println("Invalid Input");
                    break;

                }

                switch (vehicle) {

                    case 1:

                        if (cc <= 150) {
                            premium = 1000;
                        } else if (cc <= 350) {
                            premium = 2000;
                        } else {
                            premium = 3000;
                        }

                        break;

                    case 2:

                        if (cc <= 1000) {
                            premium = 3000;
                        } else if (cc <= 2000) {
                            premium = 5000;
                        } else {
                            premium = 8000;
                        }

                        break;

                    default:

                        System.out.println("Invalid Vehicle Type");
                        break;
                }

                if (vehicle == 1 || vehicle == 2) {

                    if (vehicleAge > 10) {
                        premium = premium + (premium * 0.20);
                    } else if (vehicleAge > 5) {
                        premium = premium + (premium * 0.10);
                    }

                    System.out.println("Insurance Premium: Rs." + premium);
                }

                break;

            // Q4. Cinema Ticket Booking
            case 4:

                System.out.println("1. 2D Movie");
                System.out.println("2. 3D Movie");

                System.out.print("Select movie type: ");
                int movie = sc.nextInt();

                System.out.println("1. Silver");
                System.out.println("2. Gold");
                System.out.println("3. Platinum");

                System.out.print("Select seat category: ");
                int seat = sc.nextInt();

                System.out.print("Enter number of tickets: ");
                int tickets = sc.nextInt();

                double ticketPrice = 0;

                if (tickets <= 0) {

                    System.out.println("Invalid Ticket Count");
                    break;

                }

                switch (movie) {

                    case 1:

                        switch (seat) {

                            case 1:
                                ticketPrice = 150;
                                break;

                            case 2:
                                ticketPrice = 200;
                                break;

                            case 3:
                                ticketPrice = 300;
                                break;

                            default:
                                System.out.println("Invalid Seat Category");
                                break;
                        }

                        break;

                    case 2:

                        switch (seat) {

                            case 1:
                                ticketPrice = 200;
                                break;

                            case 2:
                                ticketPrice = 250;
                                break;

                            case 3:
                                ticketPrice = 350;
                                break;

                            default:
                                System.out.println("Invalid Seat Category");
                                break;
                        }

                        break;

                    default:

                        System.out.println("Invalid Movie Type");
                        break;
                }

                if ((movie == 1 || movie == 2) &&
                        (seat >= 1 && seat <= 3)) {

                    double total = ticketPrice * tickets;

                    if (tickets >= 5) {
                        total = total - (total * 0.10);
                    }

                    System.out.println("Price Per Ticket: Rs." + ticketPrice);
                    System.out.println("Number of Tickets: " + tickets);
                    System.out.println("Total Ticket Cost: Rs." + total);
                }

                break;

            // Q5. Employee Performance Rating
            case 5:

                System.out.print("Enter employee performance score (0-100): ");
                int score = sc.nextInt();

                if (score < 0 || score > 100) {

                    System.out.println("Invalid Score");

                } else if (score >= 90) {

                    System.out.println("Rating: Excellent");

                } else if (score >= 75) {

                    System.out.println("Rating: Good");
                } else if (score >= 50) {

                    System.out.println("Rating: Average");
                } else {
                    System.out.println("Rating: Needs Improvement");
                }
                break;
            default:
                System.out.println("Invalid Choice");
        }
        sc.close();
    }
}
