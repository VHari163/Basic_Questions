
import java.util.Scanner;

// Parent class
class Account {

    private long accountNumber;
    private String holderName;
    private double balance;

    // Constructor
    Account(long accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Getters
    public long getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // Common calculation method
    public double calculateAmount() {
        return balance;
    }

    // Display method
    public void displayDetails() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.println("Balance        : Rs." + balance);
    }
}

// Child class 1
class SavingsAccount extends Account {

    private double interestRate = 4.0;

    SavingsAccount(long number, String name, double balance) {
        super(number, name, balance);
    }

    // Method overriding
    @Override
    public double calculateAmount() {
        double interest = getBalance() * interestRate / 100;
        return getBalance() + interest;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n----- SAVINGS ACCOUNT -----");

        super.displayDetails();

        System.out.println("Interest Rate  : " + interestRate + "%");
        System.out.println("Interest       : Rs."
                + (getBalance() * interestRate / 100));
        System.out.println("Final Balance  : Rs." + calculateAmount());
    }
}

// Child class 2
class CurrentAccount extends Account {

    private double serviceCharge = 500;

    CurrentAccount(long number, String name, double balance) {
        super(number, name, balance);
    }

    // Method overriding
    @Override
    public double calculateAmount() {
        return getBalance() - serviceCharge;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n----- CURRENT ACCOUNT -----");

        super.displayDetails();

        System.out.println("Service Charge : Rs." + serviceCharge);
        System.out.println("Final Balance  : Rs." + calculateAmount());
    }
}

// Child class 3
class FixedDepositAccount extends Account {

    private double interestRate = 7.0;
    private int years;

    FixedDepositAccount(long number, String name,
                        double balance, int years) {
        super(number, name, balance);
        this.years = years;
    }

    // Method overriding
    @Override
    public double calculateAmount() {
        double interest = getBalance() * interestRate * years / 100;
        return getBalance() + interest;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n----- FIXED DEPOSIT ACCOUNT -----");

        super.displayDetails();

        System.out.println("Interest Rate  : " + interestRate + "%");
        System.out.println("Duration       : " + years + " years");
        System.out.println("Interest       : Rs."
                + (getBalance() * interestRate * years / 100));
        System.out.println("Maturity Amount: Rs." + calculateAmount());
    }
}

// Main class
public class BankingAccountTypes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account[] accounts = new Account[3];

        // Savings account
        System.out.println("Enter Savings Account Details");

        System.out.print("Account Number: ");
        long savingsNumber = sc.nextLong();
        sc.nextLine();

        System.out.print("Holder Name: ");
        String savingsName = sc.nextLine();

        System.out.print("Balance: ");
        double savingsBalance = sc.nextDouble();

        accounts[0] = new SavingsAccount(
                savingsNumber, savingsName, savingsBalance);

        // Current account
        System.out.println("\nEnter Current Account Details");

        System.out.print("Account Number: ");
        long currentNumber = sc.nextLong();
        sc.nextLine();

        System.out.print("Holder Name: ");
        String currentName = sc.nextLine();

        System.out.print("Balance: ");
        double currentBalance = sc.nextDouble();

        accounts[1] = new CurrentAccount(
                currentNumber, currentName, currentBalance);

        // Fixed deposit account
        System.out.println("\nEnter Fixed Deposit Account Details");

        System.out.print("Account Number: ");
        long fdNumber = sc.nextLong();
        sc.nextLine();

        System.out.print("Holder Name: ");
        String fdName = sc.nextLine();

        System.out.print("Deposit Amount: ");
        double fdBalance = sc.nextDouble();

        System.out.print("Duration (years): ");
        int years = sc.nextInt();

        accounts[2] = new FixedDepositAccount(
                fdNumber, fdName, fdBalance, years);

        // Display all account details
        System.out.println("\n========== BANK ACCOUNT REPORT ==========");

        for (int i = 0; i < accounts.length; i++) {
            accounts[i].displayDetails();
        }

        sc.close();
    }
}
