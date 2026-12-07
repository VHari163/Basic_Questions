
import java.util.Scanner;

class Calculator {

    // Addition of two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Addition of three integers
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Addition of two doubles
    public double add(double a, double b) {
        return a + b;
    }

    // Addition of different data types
    public double add(int a, double b) {
        return a + b;
    }

    // Multiplication of two integers
    public int multiply(int a, int b) {
        return a * b;
    }

    // Multiplication of three integers
    public int multiply(int a, int b, int c) {
        return a * b * c;
    }

    // Multiplication of two doubles
    public double multiply(double a, double b) {
        return a * b;
    }

    // Multiplication of different data types
    public double multiply(int a, double b) {
        return a * b;
    }
}

public class CalculatorApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Calculator cal = new Calculator();

        System.out.println("========== CALCULATOR ==========");

        // Addition
        System.out.println("\n----- ADDITION -----");

        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Addition: " + cal.add(a, b));

        System.out.print("\nEnter three integers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        System.out.println("Addition: " + cal.add(x, y, z));

        System.out.print("\nEnter two double values: ");
        double d1 = sc.nextDouble();
        double d2 = sc.nextDouble();

        System.out.println("Addition: " + cal.add(d1, d2));

        System.out.print("\nEnter an integer and a double: ");
        int num1 = sc.nextInt();
        double num2 = sc.nextDouble();

        System.out.println("Addition: " + cal.add(num1, num2));

        // Multiplication
        System.out.println("\n----- MULTIPLICATION -----");

        System.out.print("\nEnter two integers: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();

        System.out.println("Multiplication: " + cal.multiply(m1, m2));

        System.out.print("\nEnter three integers: ");
        int p1 = sc.nextInt();
        int p2 = sc.nextInt();
        int p3 = sc.nextInt();

        System.out.println("Multiplication: " + cal.multiply(p1, p2, p3));

        System.out.print("\nEnter two double values: ");
        double md1 = sc.nextDouble();
        double md2 = sc.nextDouble();

        System.out.println("Multiplication: " + cal.multiply(md1, md2));

        System.out.print("\nEnter an integer and a double: ");
        int mn1 = sc.nextInt();
        double mn2 = sc.nextDouble();

        System.out.println("Multiplication: " + cal.multiply(mn1, mn2));

        sc.close();
    }
}
