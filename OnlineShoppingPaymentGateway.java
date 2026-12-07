
import java.util.Scanner;

// Interface
interface PaymentGateway {

    void makePayment();

    void refundPayment();
}

// UPI Class
class UPI implements PaymentGateway {

    double amount;
    String upiId;

    UPI(double amount, String upiId) {
        this.amount = amount;
        this.upiId = upiId;
    }

    @Override
    public void makePayment() {
        System.out.println("\n----- UPI PAYMENT -----");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("UPI Payment Successful!");
    }

    @Override
    public void refundPayment() {
        System.out.println("\n----- UPI REFUND -----");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Refund Amount: Rs." + amount);
        System.out.println("UPI Refund Successful!");
    }
}

// Credit Card Class
class CreditCard implements PaymentGateway {

    double amount;
    String cardHolder;
    String lastFourDigits;

    CreditCard(double amount, String cardHolder,
               String lastFourDigits) {

        this.amount = amount;
        this.cardHolder = cardHolder;
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public void makePayment() {
        System.out.println("\n----- CREDIT CARD PAYMENT -----");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Card Number: XXXX-XXXX-XXXX-" + lastFourDigits);
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Credit Card Payment Successful!");
    }

    @Override
    public void refundPayment() {
        System.out.println("\n----- CREDIT CARD REFUND -----");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Refund Amount: Rs." + amount);
        System.out.println("Credit Card Refund Successful!");
    }
}

// Debit Card Class
class DebitCard implements PaymentGateway {

    double amount;
    String cardHolder;
    String lastFourDigits;

    DebitCard(double amount, String cardHolder,
              String lastFourDigits) {

        this.amount = amount;
        this.cardHolder = cardHolder;
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public void makePayment() {
        System.out.println("\n----- DEBIT CARD PAYMENT -----");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Card Number: XXXX-XXXX-XXXX-" + lastFourDigits);
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Debit Card Payment Successful!");
    }

    @Override
    public void refundPayment() {
        System.out.println("\n----- DEBIT CARD REFUND -----");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Refund Amount: Rs." + amount);
        System.out.println("Debit Card Refund Successful!");
    }
}

// Main Class
public class OnlineShoppingPaymentGateway {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PaymentGateway payment = null;

        System.out.println("===== ONLINE SHOPPING PAYMENT GATEWAY =====");
        System.out.println("1. UPI");
        System.out.println("2. Credit Card");
        System.out.println("3. Debit Card");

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

                payment = new UPI(amount, upiId);
                break;

            case 2:
                System.out.print("Enter Card Holder Name: ");
                String creditHolder = sc.nextLine();

                System.out.print("Enter Last 4 Digits of Card: ");
                String creditDigits = sc.nextLine();

                payment = new CreditCard(
                    amount, creditHolder, creditDigits
                );
                break;

            case 3:
                System.out.print("Enter Card Holder Name: ");
                String debitHolder = sc.nextLine();

                System.out.print("Enter Last 4 Digits of Card: ");
                String debitDigits = sc.nextLine();

                payment = new DebitCard(
                    amount, debitHolder, debitDigits
                );
                break;

            default:
                System.out.println("Invalid Payment Method.");
                sc.close();
                return;
        }

        int option;

        do {
            System.out.println("\n===== TRANSACTION MENU =====");
            System.out.println("1. Make Payment");
            System.out.println("2. Refund Payment");
            System.out.println("3. Exit");

            System.out.print("Enter Your Choice: ");
            option = sc.nextInt();

            switch (option) {

                case 1:
                    payment.makePayment();
                    break;

                case 2:
                    payment.refundPayment();
                    break;

                case 3:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (option != 3);

        sc.close();
    }
}
