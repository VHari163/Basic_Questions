
import java.util.Scanner;

// Parent Class
class Shape {

    double area() {
        return 0;
    }
}

// Circle Class
class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

// Rectangle Class
class Rectangle extends Shape {

    double length;
    double breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double area() {
        return length * breadth;
    }
}

// Triangle Class
class Triangle extends Shape {

    double base;
    double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

// Main Class
public class ShapeAreaCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Shape shape = null;

        System.out.println("===== SHAPE AREA CALCULATOR =====");
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");

        System.out.print("Select Shape: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter Radius: ");
                double radius = sc.nextDouble();

                if (radius <= 0) {
                    System.out.println("Invalid Radius.");
                    sc.close();
                    return;
                }

                shape = new Circle(radius);
                break;

            case 2:
                System.out.print("Enter Length: ");
                double length = sc.nextDouble();

                System.out.print("Enter Breadth: ");
                double breadth = sc.nextDouble();

                if (length <= 0 || breadth <= 0) {
                    System.out.println("Invalid Dimensions.");
                    sc.close();
                    return;
                }

                shape = new Rectangle(length, breadth);
                break;

            case 3:
                System.out.print("Enter Base: ");
                double base = sc.nextDouble();

                System.out.print("Enter Height: ");
                double height = sc.nextDouble();

                if (base <= 0 || height <= 0) {
                    System.out.println("Invalid Dimensions.");
                    sc.close();
                    return;
                }

                shape = new Triangle(base, height);
                break;

            default:
                System.out.println("Invalid Shape Selection.");
                sc.close();
                return;
        }

        // Runtime Polymorphism
        System.out.printf("Area = %.2f%n", shape.area());

        sc.close();
    }
}
