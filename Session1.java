
import java.util.Scanner;

public class Session1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SECTION 1: BASIC LOGIC AND MATHEMATICAL OPERATIONS =====");
        System.out.println("1. Shopping Cart Final Bill");
        System.out.println("2. Employee Attendance Salary");
        System.out.println("3. ATM Cash Withdrawal");
        System.out.println("4. Train Ticket Fare Calculator");
        System.out.println("5. Electricity Consumption Analyzer");

        System.out.print("\nEnter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            // Q1. Shopping Cart Final Bill
            case 1:

                double subtotal = 0;

                for (int i = 1; i <= 5; i++) {

                    System.out.print("Enter price of product " + i + ": ");
                    double price = sc.nextDouble();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    subtotal += price * quantity;
                }

                double gst = subtotal * 0.18;
                double discount = 0;

                if (subtotal > 3000) {
                    discount = subtotal * 0.05;
                }

                double finalBill = subtotal + gst - discount;

                System.out.println("\nSubtotal: " + subtotal);
                System.out.println("GST: " + gst);
                System.out.println("Discount: " + discount);
                System.out.println("Final Bill: " + finalBill);

                break;


            // Q2. Employee Attendance Salary
            case 2:

                System.out.print("Enter monthly salary: ");
                double salary = sc.nextDouble();

                System.out.print("Enter total working days: ");
                int workingDays = sc.nextInt();

                System.out.print("Enter attended days: ");
                int attendedDays = sc.nextInt();

                if (salary >= 0 && workingDays > 0 &&
                    attendedDays >= 0 && attendedDays <= workingDays) {

                    double dailySalary = salary / workingDays;
                    double payableSalary = dailySalary * attendedDays;

                    System.out.println("Daily Salary: " + dailySalary);
                    System.out.println("Payable Salary: " + payableSalary);

                } else {
                    System.out.println("Invalid Input");
                }

                break;


            // Q3. ATM Cash Withdrawal
            case 3:

                System.out.print("Enter account balance: ");
                double balance = sc.nextDouble();

                System.out.print("Enter withdrawal amount: ");
                double amount = sc.nextDouble();

                double minimumBalance = 1000;

                if (balance < minimumBalance) {
                    System.out.println("Balance is below minimum balance");
                }
                else if (amount <= 0) {
                    System.out.println("Invalid withdrawal amount");
                }
                else if (amount % 100 != 0) {
                    System.out.println("Enter amount in multiples of 100");
                }
                else if (amount > balance - minimumBalance) {
                    System.out.println("Insufficient Funds");
                }
                else {

                    balance = balance - amount;

                    System.out.println("Withdrawal Successful");
                    System.out.println("Remaining Balance: " + balance);
                }

                break;


            // Q4. Train Ticket Fare Calculator
            case 4:

                System.out.print("Enter passenger age: ");
                int age = sc.nextInt();

                System.out.print("Enter distance in km: ");
                double distance = sc.nextDouble();

                System.out.println("1. General");
                System.out.println("2. Sleeper");
                System.out.println("3. AC");

                System.out.print("Select class: ");
                int trainChoice = sc.nextInt();

                double rate = 0;

                if (age < 0 || distance <= 0) {
                    System.out.println("Invalid Input");
                    break;
                }

                switch (trainChoice) {

                    case 1:
                        rate = 0.50;
                        break;

                    case 2:
                        rate = 1.50;
                        break;

                    case 3:
                        rate = 3.00;
                        break;

                    default:
                        System.out.println("Invalid Class");
                        break;
                }

                if (trainChoice >= 1 && trainChoice <= 3) {

                    double fare = distance * rate;

                    if (age < 5) {
                        fare = 0;
                    }
                    else if (age <= 12) {
                        fare = fare * 0.50;
                    }
                    else if (age >= 60) {
                        fare = fare * 0.70;
                    }

                    System.out.println("Ticket Fare: Rs." + fare);
                }

                break;


            // Q5. Electricity Consumption Analyzer
            case 5:

                int units[] = new int[6];

                int total = 0;
                int highest = 0;
                int highestMonth = 0;

                for (int i = 0; i < units.length; i++) {

                    System.out.print("Enter units for month " + (i + 1) + ": ");
                    units[i] = sc.nextInt();

                    if (units[i] < 0) {
                        System.out.println("Invalid Units");
                        sc.close();
                        return;
                    }

                    total += units[i];

                    if (i == 0 || units[i] > highest) {
                        highest = units[i];
                        highestMonth = i + 1;
                    }
                }

                double average = total / 6.0;

                System.out.println("\nTotal Consumption: " + total);
                System.out.println("Average Consumption: " + average);
                System.out.println("Highest Consumption: " + highest);
                System.out.println("Highest Consumption Month: " + highestMonth);

                break;


            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
