
import java.util.Scanner;

class EmployeeBonus {

    // Bonus based on salary and performance rating
    public double calculateBonus(double salary, int rating) {

        double percentage = 0;

        if (rating == 5) {
            percentage = 20;
        } else if (rating == 4) {
            percentage = 15;
        } else if (rating == 3) {
            percentage = 10;
        } else if (rating == 2) {
            percentage = 5;
        } else if (rating == 1) {
            percentage = 0;
        } else {
            System.out.println("Invalid performance rating!");
            return 0;
        }

        return salary * percentage / 100;
    }

    // Bonus based on salary, performance rating and experience
    public double calculateBonus(double salary, int rating, int experience) {

        double performanceBonus = calculateBonus(salary, rating);

        double experienceBonus = calculateExperienceBonus(
                salary, experience);

        return performanceBonus + experienceBonus;
    }

    // Separate method to calculate experience bonus
    public double calculateExperienceBonus(double salary, int experience) {

        double percentage = 0;

        if (experience >= 5) {
            percentage = 15;
        } else if (experience >= 3) {
            percentage = 10;
        } else if (experience >= 1) {
            percentage = 5;
        }

        return salary * percentage / 100;
    }
}

public class EmployeeBonusCalculation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeBonus employee = new EmployeeBonus();

        System.out.println("========== EMPLOYEE BONUS CALCULATION ==========");

        System.out.print("Enter Employee Salary: ");
        double salary = sc.nextDouble();

        if (salary <= 0) {
            System.out.println("Invalid salary!");
            sc.close();
            return;
        }

        // Bonus based on performance rating
        System.out.println("\n----- BONUS BASED ON PERFORMANCE -----");

        System.out.print("Enter Performance Rating (1-5): ");
        int rating = sc.nextInt();

        double performanceBonus = employee.calculateBonus(salary, rating);

        System.out.println("Performance Bonus: Rs." + performanceBonus);

        // Bonus based on experience
        System.out.println("\n----- BONUS BASED ON EXPERIENCE -----");

        System.out.print("Enter Years of Experience: ");
        int experience = sc.nextInt();

        if (experience < 0) {
            System.out.println("Invalid experience!");
            sc.close();
            return;
        }

        double experienceBonus = employee.calculateExperienceBonus(
                salary, experience);

        System.out.println("Experience Bonus: Rs." + experienceBonus);

        // Combined bonus
        System.out.println("\n----- COMBINED BONUS -----");

        double totalBonus = employee.calculateBonus(
                salary, rating, experience);

        System.out.println("Total Bonus: Rs." + totalBonus);

        sc.close();
    }
}
