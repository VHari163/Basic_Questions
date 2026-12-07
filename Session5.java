
import java.util.Scanner;

public class Session5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SECTION 5: ARRAYS AND MATRICES =====");
        System.out.println("1. Student Rank List");
        System.out.println("2. Array Rotation");
        System.out.println("3. Find Majority Element");
        System.out.println("4. Matrix Transpose");
        System.out.println("5. Matrix Diagonal Analysis");

        System.out.print("\nEnter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            // Q1. Student Rank List
            case 1: {

                System.out.print("Enter number of students: ");
                int n = sc.nextInt();

                if (n <= 0) {
                    System.out.println("Invalid Number of Students");
                    break;
                }

                String names[] = new String[n];
                int marks[] = new int[n];
                int rank[] = new int[n];

                // Accept student details
                for (int i = 0; i < n; i++) {

                    System.out.print("Enter student name: ");
                    names[i] = sc.next();

                    System.out.print("Enter marks: ");
                    marks[i] = sc.nextInt();
                }

                // Calculate ranks
                for (int i = 0; i < n; i++) {

                    rank[i] = 1;

                    for (int j = 0; j < n; j++) {

                        if (marks[j] > marks[i]) {
                            rank[i]++;
                        }
                    }
                }

                System.out.println("\n===== STUDENT RANK LIST =====");

                for (int i = 0; i < n; i++) {

                    System.out.println(
                        "Name: " + names[i] +
                        " Marks: " + marks[i] +
                        " Rank: " + rank[i]
                    );
                }

                System.out.println("\n===== TOP THREE STUDENTS =====");

                for (int r = 1; r <= 3; r++) {

                    for (int i = 0; i < n; i++) {

                        if (rank[i] == r) {

                            System.out.println(
                                "Rank " + r + ": " +
                                names[i] + " - " + marks[i]
                            );
                        }
                    }
                }

                break;
            }


            // Q2. Array Rotation
            case 2: {

                System.out.print("Enter array size: ");
                int n = sc.nextInt();

                if (n <= 0) {
                    System.out.println("Invalid Array Size");
                    break;
                }

                int arr[] = new int[n];

                System.out.println("Enter array elements:");

                for (int i = 0; i < n; i++) {
                    arr[i] = sc.nextInt();
                }

                System.out.print("Enter rotation positions: ");
                int k = sc.nextInt();

                if (k < 0) {
                    System.out.println("Invalid Rotation");
                    break;
                }

                k = k % n;

                // Reverse entire array
                int start = 0;
                int end = n - 1;

                while (start < end) {

                    int temp = arr[start];
                    arr[start] = arr[end];
                    arr[end] = temp;

                    start++;
                    end--;
                }

                // Reverse first K elements
                start = 0;
                end = k - 1;

                while (start < end) {

                    int temp = arr[start];
                    arr[start] = arr[end];
                    arr[end] = temp;

                    start++;
                    end--;
                }

                // Reverse remaining elements
                start = k;
                end = n - 1;

                while (start < end) {

                    int temp = arr[start];
                    arr[start] = arr[end];
                    arr[end] = temp;

                    start++;
                    end--;
                }

                System.out.println("Left Rotated Array:");

                for (int i = 0; i < n; i++) {
                    System.out.print(arr[i] + " ");
                }

                break;
            }


            // Q3. Find Majority Element
            case 3: {

                System.out.print("Enter array size: ");
                int n = sc.nextInt();

                if (n <= 0) {
                    System.out.println("Invalid Array Size");
                    break;
                }

                int arr[] = new int[n];

                System.out.println("Enter array elements:");

                for (int i = 0; i < n; i++) {
                    arr[i] = sc.nextInt();
                }

                // Find candidate using Boyer-Moore Voting
                int candidate = 0;
                int count = 0;

                for (int i = 0; i < n; i++) {

                    if (count == 0) {
                        candidate = arr[i];
                        count = 1;
                    }
                    else if (arr[i] == candidate) {
                        count++;
                    }
                    else {
                        count--;
                    }
                }

                // Verify candidate
                count = 0;

                for (int i = 0; i < n; i++) {

                    if (arr[i] == candidate) {
                        count++;
                    }
                }

                if (count > n / 2) {
                    System.out.println("Majority Element: " + candidate);
                }
                else {
                    System.out.println("No Majority Element");
                }

                break;
            }


            // Q4. Matrix Transpose
            case 4: {

                System.out.print("Enter number of rows: ");
                int rows = sc.nextInt();

                System.out.print("Enter number of columns: ");
                int cols = sc.nextInt();

                if (rows <= 0 || cols <= 0) {
                    System.out.println("Invalid Matrix Size");
                    break;
                }

                // In-place transpose requires a square matrix
                if (rows != cols) {
                    System.out.println(
                        "In-place transpose requires a square matrix"
                    );
                    break;
                }

                int matrix[][] = new int[rows][cols];

                System.out.println("Enter matrix elements:");

                for (int i = 0; i < rows; i++) {

                    for (int j = 0; j < cols; j++) {

                        matrix[i][j] = sc.nextInt();
                    }
                }

                // Transpose without another matrix
                for (int i = 0; i < rows; i++) {

                    for (int j = i + 1; j < cols; j++) {

                        int temp = matrix[i][j];

                        matrix[i][j] = matrix[j][i];

                        matrix[j][i] = temp;
                    }
                }

                System.out.println("Transpose Matrix:");

                for (int i = 0; i < rows; i++) {

                    for (int j = 0; j < cols; j++) {

                        System.out.print(matrix[i][j] + " ");
                    }

                    System.out.println();
                }

                break;
            }


            // Q5. Matrix Diagonal Analysis
            case 5: {

                System.out.print("Enter matrix size: ");
                int n = sc.nextInt();

                if (n <= 0) {
                    System.out.println("Invalid Matrix Size");
                    break;
                }

                int matrix[][] = new int[n][n];

                System.out.println("Enter matrix elements:");

                for (int i = 0; i < n; i++) {

                    for (int j = 0; j < n; j++) {

                        matrix[i][j] = sc.nextInt();
                    }
                }

                int primary = 0;
                int secondary = 0;

                // Calculate diagonal sums
                for (int i = 0; i < n; i++) {

                    primary = primary + matrix[i][i];

                    secondary = secondary + matrix[i][n - 1 - i];
                }

                System.out.println("Primary Diagonal Sum: " + primary);
                System.out.println("Secondary Diagonal Sum: " + secondary);

                if (primary > secondary) {
                    System.out.println("Primary Diagonal is Larger");
                }
                else if (secondary > primary) {
                    System.out.println("Secondary Diagonal is Larger");
                }
                else {
                    System.out.println("Both Diagonals are Equal");
                }

                break;
            }


            default:

                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
