
import java.util.Scanner;

// Abstract Parent Class
abstract class Attendance {

    int employeeId;
    String employeeName;

    Attendance(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    // Abstract Method
    abstract double calculateWorkingHours();

    // Concrete Method
    void displayAttendance() {
        System.out.println("\n===== ATTENDANCE REPORT =====");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.printf("Working Hours: %.2f hours%n",
                calculateWorkingHours());
    }
}

// Office Attendance
class OfficeAttendance extends Attendance {

    double checkIn;
    double checkOut;
    double breakHours;

    OfficeAttendance(int id, String name,
                     double checkIn, double checkOut,
                     double breakHours) {

        super(id, name);

        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.breakHours = breakHours;
    }

    @Override
    double calculateWorkingHours() {
        return checkOut - checkIn - breakHours;
    }

    @Override
    void displayAttendance() {
        System.out.println("\n----- OFFICE ATTENDANCE -----");
        System.out.println("Check In: " + checkIn);
        System.out.println("Check Out: " + checkOut);
        System.out.println("Break Hours: " + breakHours);

        super.displayAttendance();
    }
}

// Remote Attendance
class RemoteAttendance extends Attendance {

    double loginTime;
    double logoutTime;
    double breakHours;

    RemoteAttendance(int id, String name,
                     double loginTime, double logoutTime,
                     double breakHours) {

        super(id, name);

        this.loginTime = loginTime;
        this.logoutTime = logoutTime;
        this.breakHours = breakHours;
    }

    @Override
    double calculateWorkingHours() {
        return logoutTime - loginTime - breakHours;
    }

    @Override
    void displayAttendance() {
        System.out.println("\n----- REMOTE ATTENDANCE -----");
        System.out.println("Login Time: " + loginTime);
        System.out.println("Logout Time: " + logoutTime);
        System.out.println("Break Hours: " + breakHours);

        super.displayAttendance();
    }
}

// Main Class
public class EmployeeAttendanceSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Attendance attendance = null;

        System.out.println("===== EMPLOYEE ATTENDANCE SYSTEM =====");
        System.out.println("1. Office Attendance");
        System.out.println("2. Remote Attendance");

        System.out.print("Select Attendance Type: ");
        int choice = sc.nextInt();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter Check-In Time (e.g. 9): ");
                double checkIn = sc.nextDouble();

                System.out.print("Enter Check-Out Time (e.g. 18): ");
                double checkOut = sc.nextDouble();

                System.out.print("Enter Break Hours: ");
                double officeBreak = sc.nextDouble();

                if (checkOut <= checkIn || officeBreak < 0
                        || officeBreak >= checkOut - checkIn) {
                    System.out.println("Invalid Attendance Details.");
                    sc.close();
                    return;
                }

                attendance = new OfficeAttendance(
                    id, name, checkIn, checkOut, officeBreak
                );
                break;

            case 2:
                System.out.print("Enter Login Time (e.g. 10): ");
                double login = sc.nextDouble();

                System.out.print("Enter Logout Time (e.g. 19): ");
                double logout = sc.nextDouble();

                System.out.print("Enter Break Hours: ");
                double remoteBreak = sc.nextDouble();

                if (logout <= login || remoteBreak < 0
                        || remoteBreak >= logout - login) {
                    System.out.println("Invalid Attendance Details.");
                    sc.close();
                    return;
                }

                attendance = new RemoteAttendance(
                    id, name, login, logout, remoteBreak
                );
                break;

            default:
                System.out.println("Invalid Attendance Type.");
                sc.close();
                return;
        }

        // Runtime Polymorphism
        attendance.displayAttendance();

        sc.close();
    }
}
