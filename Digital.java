import java.util.Scanner;
class DigitalWallet {
    private int id;
    private String name;
    private double Balance;
    // Getter and Setter for ID
    public int getId() {
        return id;
    }
    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        }
        else {
            System.out.println("Invalid User ID!");
        }
    }
    // Getter and Setter for Name
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
        else {
            System.out.println("Invalid Username!");
        }
    }
    // Getter for Balance
    public double getBalance() {
        return Balance;
    }
    // Do not allow direct balance modification using a setter
    // Add money
    public void addMoney(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Amount! Enter a positive amount.");
        }
        else {
            Balance += amount;
            System.out.println("\nMoney Added Successfully!");
            System.out.println("Added Amount: Rs. " + amount);
            System.out.println("Available Balance: Rs. " + Balance);
        }
    }
    // Make payment
    public void makePayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Payment Amount!");
        }
        else if (amount > Balance) {
            System.out.println("Insufficient Wallet Balance!");
        }
        else {
            Balance -= amount;
            System.out.println("\nPayment Successful!");
            System.out.println("Paid Amount: Rs. " + amount);
            System.out.println("Remaining Balance: Rs. " + Balance);
        }
    }
    // Display wallet details
    public void displayDetails() {
        System.out.println("\n========== WALLET DETAILS ==========");
        System.out.println("User ID   : " + id);
        System.out.println("Username  : " + name);
        System.out.println("Balance   : Rs. " + Balance);
        System.out.println("====================================");
    }
}
public class Digital {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DigitalWallet wallet = new DigitalWallet();
        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        wallet.setId(id);
        System.out.print("Enter Username: ");
        String name = sc.nextLine();
        wallet.setName(name);
        int choice;
        do {
            System.out.println("\n========== DIGITAL WALLET ==========");
            System.out.println("1. Add Money");
            System.out.println("2. Make Payment");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Wallet Details");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Amount to Add: ");
                    double addAmount = sc.nextDouble();
                    wallet.addMoney(addAmount);
                    break;
                case 2:
                    System.out.print("Enter Payment Amount: ");
                    double payment = sc.nextDouble();
                    wallet.makePayment(payment);
                    break;
                case 3:
                    System.out.println("Available Balance: Rs. " + wallet.getBalance());
                    break;
                case 4:
                    wallet.displayDetails();
                    break;
                case 5:
                    System.out.println("Thank You for Using Digital Wallet!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 5);
        sc.close();
    }
}
