import java.util.Scanner;
class EmployeesAccount {
    private int employee_ID;
    private String username;
    private String password;
    private String access_level;
    // Default constructor
    public EmployeesAccount() {
    }
    // Getter and Setter for Employee ID
    public int getEmployee_ID() {
        return employee_ID;
    }
    public void setEmployee_ID(int employee_ID) {
        if (employee_ID > 0) {
            this.employee_ID = employee_ID;
        }
        else {
            System.out.println("Invalid Employee ID!");
        }
    }
    // Getter and Setter for Username
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        if (username != null && !username.trim().isEmpty()) {
            this.username = username;
        }
        else {
            System.out.println("Invalid Username!");
        }
    }
    // Do not create a password getter
    public void setPassword(String password) {
        if (password != null && password.length() >= 6) {
            this.password = password;
        }
        else {
            System.out.println("Password must contain at least 6 characters!");
        }
    }
    // Getter and Setter for Access Level
    public String getAccess_level() {
        return access_level;
    }
    public void setAccess_level(String access_level) {
        if (access_level != null && !access_level.trim().isEmpty()) {
            this.access_level = access_level;
        }
        else {
            System.out.println("Invalid Access Level!");
        }
    }
    // Verify old password and update new password
    public void updatePassword(String oldPassword, String newPassword) {
        if (this.password == null || !this.password.equals(oldPassword)) {
            System.out.println("Incorrect Old Password!");
        }
        else if (newPassword == null || newPassword.length() < 6) {
            System.out.println("New Password must contain at least 6 characters!");
        }
        else if (this.password.equals(newPassword)) {
            System.out.println("New Password must be different from old password!");
        }
        else {
            this.password = newPassword;
            System.out.println("Password Updated Successfully!");
        }
    }
    // Display employee details
    public void displayDetails() {
        System.out.println("\n======= EMPLOYEE DETAILS =======");
        System.out.println("Employee ID  : " + employee_ID);
        System.out.println("Username     : " + username);
        System.out.println("Access Level : " + access_level);
        // Password is not displayed
        System.out.println("Password     : ********");
        System.out.println("================================");
    }
}
public class EmployeeAccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeesAccount employee = new EmployeesAccount();
        // Employee details
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        employee.setEmployee_ID(id);
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        employee.setUsername(username);
        System.out.print("Create Password: ");
        String password = sc.nextLine();
        employee.setPassword(password);
        System.out.print("Enter Access Level: ");
        String access = sc.nextLine();
        employee.setAccess_level(access);
        int choice;
        do {
            System.out.println("\n======= EMPLOYEE ACCESS MENU =======");
            System.out.println("1. Display Employee Details");
            System.out.println("2. Update Password");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    employee.displayDetails();
                    break;
                case 2:
                    System.out.print("Enter Old Password: ");
                    String oldPassword = sc.nextLine();
                    System.out.print("Enter New Password: ");
                    String newPassword = sc.nextLine();
                    employee.updatePassword(oldPassword, newPassword);
                    break;
                case 3:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 3);
        sc.close();
    }
}