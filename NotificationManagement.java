
import java.util.Scanner;

// Parent class
class Notification {

    // Parent method
    public void sendNotification() {
        System.out.println("Sending a notification...");
    }
}

// Child class 1
class EmailNotification extends Notification {

    private String email;
    private String message;

    EmailNotification(String email, String message) {
        this.email = email;
        this.message = message;
    }

    // Method overriding
    @Override
    public void sendNotification() {
        System.out.println("\n----- EMAIL NOTIFICATION -----");
        System.out.println("To      : " + email);
        System.out.println("Message : " + message);
        System.out.println("Email notification sent successfully!");
    }
}

// Child class 2
class SMSNotification extends Notification {

    private String mobileNumber;
    private String message;

    SMSNotification(String mobileNumber, String message) {
        this.mobileNumber = mobileNumber;
        this.message = message;
    }

    // Method overriding
    @Override
    public void sendNotification() {
        System.out.println("\n----- SMS NOTIFICATION -----");
        System.out.println("Mobile  : " + mobileNumber);
        System.out.println("Message : " + message);
        System.out.println("SMS notification sent successfully!");
    }
}

// Child class 3
class PushNotification extends Notification {

    private String deviceName;
    private String message;

    PushNotification(String deviceName, String message) {
        this.deviceName = deviceName;
        this.message = message;
    }

    // Method overriding
    @Override
    public void sendNotification() {
        System.out.println("\n----- PUSH NOTIFICATION -----");
        System.out.println("Device  : " + deviceName);
        System.out.println("Message : " + message);
        System.out.println("Push notification sent successfully!");
    }
}

// Main class
public class NotificationManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Parent class references
        Notification[] notifications = new Notification[3];

        // Email notification
        System.out.println("Enter Email Notification Details");

        System.out.print("Email Address: ");
        String email = sc.nextLine();

        System.out.print("Message: ");
        String emailMessage = sc.nextLine();

        notifications[0] = new EmailNotification(email, emailMessage);

        // SMS notification
        System.out.println("\nEnter SMS Notification Details");

        System.out.print("Mobile Number: ");
        String mobile = sc.nextLine();

        System.out.print("Message: ");
        String smsMessage = sc.nextLine();

        notifications[1] = new SMSNotification(mobile, smsMessage);

        // Push notification
        System.out.println("\nEnter Push Notification Details");

        System.out.print("Device Name: ");
        String device = sc.nextLine();

        System.out.print("Message: ");
        String pushMessage = sc.nextLine();

        notifications[2] = new PushNotification(device, pushMessage);

        // Runtime polymorphism
        System.out.println("\n========== NOTIFICATION REPORT ==========");

        for (int i = 0; i < notifications.length; i++) {
            notifications[i].sendNotification();
        }

        sc.close();
    }
}
