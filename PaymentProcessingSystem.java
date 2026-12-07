
import java.util.Scanner;

// Parent Class
class Payment {

    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void processPayment() {
        System.out.println("Processing payment...");
    }
}

// UPI Payment
class UPIPayment extends Payment {

    String upiId;

    UPIPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }

    @Override
    void processPayment() {
        System.out.println("\n----- UPI PAYMENT -----");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount: Rs." + amount);
        System.out.println("UPI Payment Successful!");
    }
}

// Card Payment
class CardPayment extends Payment {

    String cardHolder;
    String lastFourDigits;

    CardPayment(double amount, String cardHolder, String lastFourDigits) {
        super(amount);
        this.cardHolder = cardHolder;
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    void processPayment() {
        System.out.println("\n----- CARD PAYMENT -----");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Card Number: XXXX-XXXX-XXXX-" + lastFourDigits);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Card Payment Successful!");
    }
}

// Net Banking Payment
class NetBankingPayment extends Payment {

    String bankName;
    String accountHolder;

    NetBankingPayment(double amount, String bankName, String accountHolder) {
        super(amount);
        this.bankName = bankName;
        this.accountHolder = accountHolder;
    }

    @Override
    void processPayment() {
        System.out.println("\n----- NET BANKING PAYMENT -----");
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Net Banking Payment Successful!");
    }
}

// Main Class
public class PaymentProcessingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Payment payment = null;

        System.out.println("===== PAYMENT PROCESSING SYSTEM =====");
        System.out.println("1. UPI Payment");
        System.out.println("2. Card Payment");
        System.out.println("3. Net Banking Payment");

        System.out.print("Select Payment Method: ");
        int choice = sc.nextInt();

        System.out.print("Enter Payment Amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid Payment Amount.");
            sc.close();
            return;
        }

        sc.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter UPI ID: ");
                String upiId = sc.nextLine();

                payment = new UPIPayment(amount, upiId);
                break;

            case 2:
                System.out.print("Enter Card Holder Name: ");
                String cardHolder = sc.nextLine();

                System.out.print("Enter Last 4 Digits of Card: ");
                String lastFourDigits = sc.nextLine();

                payment = new CardPayment(
                    amount, cardHolder, lastFourDigits
                );
                break;

            case 3:
                System.out.print("Enter Bank Name: ");
                String bankName = sc.nextLine();

                System.out.print("Enter Account Holder Name: ");
                String accountHolder = sc.nextLine();

                payment = new NetBankingPayment(
                    amount, bankName, accountHolder
                );
                break;

            default:
                System.out.println("Invalid Payment Method.");
                sc.close();
                return;
        }

        // Runtime Polymorphism
        payment.processPayment();

        sc.close();
    }
}
