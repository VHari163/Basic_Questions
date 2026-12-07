
import java.util.Scanner;

public class Session4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SECTION 4: PATTERN PROGRAMMING =====");

        System.out.println("1. Hollow Diamond Pattern");
        System.out.println("2. Number Hourglass Pattern");
        System.out.println("3. Alphabet Increasing Pattern");
        System.out.println("4. Inverted Floyd's Triangle");

        System.out.print("\nEnter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            // Q19. Hollow Diamond Pattern
            case 1:

                System.out.print("Enter number of rows: ");
                int n = sc.nextInt();

                // Upper half
                for (int i = 1; i <= n; i++) {

                    // Print spaces
                    for (int j = i; j < n; j++) {
                        System.out.print(" ");
                    }

                    // Print stars and spaces
                    for (int j = 1; j <= (2 * i - 1); j++) {

                        if (j == 1 || j == (2 * i - 1)) {
                            System.out.print("*");
                        }
                        else {
                            System.out.print(" ");
                        }
                    }

                    System.out.println();
                }

                // Lower half
                for (int i = n - 1; i >= 1; i--) {

                    // Print spaces
                    for (int j = n; j > i; j--) {
                        System.out.print(" ");
                    }

                    // Print stars and spaces
                    for (int j = 1; j <= (2 * i - 1); j++) {

                        if (j == 1 || j == (2 * i - 1)) {
                            System.out.print("*");
                        }
                        else {
                            System.out.print(" ");
                        }
                    }

                    System.out.println();
                }

                break;


            // Q20. Number Hourglass Pattern
            case 2:

                System.out.print("Enter number of rows: ");
                int rows = sc.nextInt();

                // Upper half
                for (int i = rows; i >= 1; i--) {

                    for (int j = 1; j <= i; j++) {
                        System.out.print(j);
                    }

                    System.out.println();
                }

                // Lower half
                for (int i = 2; i <= rows; i++) {

                    for (int j = 1; j <= i; j++) {
                        System.out.print(j);
                    }

                    System.out.println();
                }

                break;


            // Q21. Alphabet Increasing Pattern
            case 3:

                System.out.print("Enter number of rows (1-26): ");
                int alphabetRows = sc.nextInt();

                if (alphabetRows < 1 || alphabetRows > 26) {
                    System.out.println("Enter rows between 1 and 26");
                    break;
                }

                for (int i = 1; i <= alphabetRows; i++) {

                    for (int j = 1; j <= i; j++) {

                        char ch = (char) ('A' + j - 1);

                        System.out.print(ch);
                    }

                    System.out.println();
                }

                break;


            // Q22. Inverted Floyd's Triangle
            case 4:

                System.out.print("Enter number of rows: ");
                int r = sc.nextInt();

                if (r <= 0) {
                    System.out.println("Invalid Rows");
                    break;
                }

                int count = 1;

                // Calculate total numbers
                int total = r * (r + 1) / 2;

                // Print inverted Floyd's triangle
                for (int i = r; i >= 1; i--) {

                    for (int j = 1; j <= i; j++) {

                        System.out.print(count + " ");

                        count++;
                    }

                    System.out.println();
                }

                break;


            default:

                System.out.println("Invalid Choice");

        }

        sc.close();
    }
}
