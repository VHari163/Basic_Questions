
import java.util.Scanner;

public class Session3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SECTION 3: LOOPS AND NUMBER LOGIC =====");
        System.out.println("1. Number to Words");
        System.out.println("2. Repeated Number Pattern");
        System.out.println("3. Strong Numbers in a Range");
        System.out.println("4. Decimal to Binary");
        System.out.println("5. Binary, Octal and Hexadecimal");
        System.out.println("6. Next Palindrome");
        System.out.println("7. Count Special Digits");
        System.out.println("8. Arithmetic Progression");

        System.out.print("\nEnter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            // Q1. Number to Words
            case 1:

                System.out.print("Enter a three-digit number: ");
                int num = sc.nextInt();

                if (num < 100 || num > 999) {
                    System.out.println("Enter a valid three-digit number");
                    break;
                }

                String ones[] = {
                    "Zero", "One", "Two", "Three", "Four",
                    "Five", "Six", "Seven", "Eight", "Nine"
                };

                String tens[] = {
                    "", "", "Twenty", "Thirty", "Forty",
                    "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
                };

                String special[] = {
                    "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen",
                    "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
                };

                int hundreds = num / 100;
                int remainder = num % 100;

                System.out.print(ones[hundreds] + " Hundred ");

                if (remainder >= 10 && remainder <= 19) {
                    System.out.print(special[remainder - 10]);
                }
                else {
                    int t = remainder / 10;
                    int o = remainder % 10;

                    if (t > 0) {
                        System.out.print(tens[t] + " ");
                    }

                    if (o > 0) {
                        System.out.print(ones[o]);
                    }
                }

                break;


            // Q2. Repeated Number Pattern
            case 2:

                System.out.print("Enter a number: ");
                int pattern = sc.nextInt();

                if (pattern < 0) {
                    System.out.println("Enter a positive number");
                    break;
                }

                int temp = pattern;
                int divisor = 1;

                while (temp >= 10) {
                    temp = temp / 10;
                    divisor = divisor * 10;
                }

                while (divisor > 0) {

                    int digit = pattern / divisor;
                    digit = digit % 10;

                    int position = 0;
                    int copy = divisor;

                    while (copy > 1) {
                        copy = copy / 10;
                        position++;
                    }

                    for (int i = 1; i <= position + 1; i++) {
                        System.out.print(digit);
                    }

                    System.out.println();

                    divisor = divisor / 10;
                }

                break;


            // Q3. Strong Numbers in a Range
            case 3:

                System.out.print("Enter starting number: ");
                int start = sc.nextInt();

                System.out.print("Enter ending number: ");
                int end = sc.nextInt();

                if (start < 0 || end < start) {
                    System.out.println("Invalid Range");
                    break;
                }

                System.out.println("Strong numbers:");

                for (int i = start; i <= end; i++) {

                    int original = i;
                    int sum = 0;

                    if (i == 0) {
                        sum = 1;
                    }

                    while (original > 0) {

                        int digit = original % 10;
                        int fact = 1;

                        for (int j = 1; j <= digit; j++) {
                            fact = fact * j;
                        }

                        sum = sum + fact;
                        original = original / 10;
                    }

                    if (sum == i) {
                        System.out.println(i);
                    }
                }

                break;


            // Q4. Decimal to Binary
            case 4:

                System.out.print("Enter a positive decimal number: ");
                int decimal = sc.nextInt();

                if (decimal < 0) {
                    System.out.println("Invalid Number");
                    break;
                }

                if (decimal == 0) {
                    System.out.println("Binary: 0");
                    break;
                }

                int binary = 0;
                int place = 1;

                while (decimal > 0) {

                    int bitRemainder = decimal % 2;

                    binary = binary + bitRemainder * place;

                    place = place * 10;
                    decimal = decimal / 2;
                }

                System.out.println("Binary: " + binary);

                break;


            // Q5. Number System Calculator
            case 5:

                System.out.print("Enter a positive decimal number: ");
                int number = sc.nextInt();

                if (number < 0) {
                    System.out.println("Invalid Number");
                    break;
                }

                // Binary conversion
                int n1 = number;
                String bin = "";

                if (n1 == 0) {
                    bin = "0";
                }

                while (n1 > 0) {
                    int rem = n1 % 2;
                    bin = rem + bin;
                    n1 = n1 / 2;
                }

                // Octal conversion
                int n2 = number;
                String oct = "";

                if (n2 == 0) {
                    oct = "0";
                }

                while (n2 > 0) {
                    int rem = n2 % 8;
                    oct = rem + oct;
                    n2 = n2 / 8;
                }

                // Hexadecimal conversion
                int n3 = number;
                String hex = "";
                String digits = "0123456789ABCDEF";

                if (n3 == 0) {
                    hex = "0";
                }

                while (n3 > 0) {
                    int rem = n3 % 16;
                    hex = digits.charAt(rem) + hex;
                    n3 = n3 / 16;
                }

                System.out.println("Binary: " + bin);
                System.out.println("Octal: " + oct);
                System.out.println("Hexadecimal: " + hex);

                break;


            // Q6. Find the Next Palindrome
            case 6:

                System.out.print("Enter a number: ");
                int input = sc.nextInt();

                if (input < 0 || input == Integer.MAX_VALUE) {
                    System.out.println("Invalid Number");
                    break;
                }

                int next = input + 1;
                boolean found = false;

                while (!found) {

                    int original = next;
                    int reverse = 0;

                    while (original > 0) {

                        int digit = original % 10;

                        reverse = reverse * 10 + digit;

                        original = original / 10;
                    }

                    if (reverse == next) {
                        found = true;
                    }
                    else {
                        next++;
                    }
                }

                System.out.println("Next Palindrome: " + next);

                break;


            // Q7. Count Special Digits
            case 7:

                System.out.print("Enter a number: ");
                int value = sc.nextInt();

                if (value < 0) {
                    System.out.println("Enter a positive number");
                    break;
                }

                int primeCount = 0;
                int evenCount = 0;
                int oddCount = 0;

                if (value == 0) {
                    evenCount = 1;
                }

                while (value > 0) {

                    int digit = value % 10;

                    // Count prime digits: 2, 3, 5, 7
                    if (digit == 2 || digit == 3 ||
                        digit == 5 || digit == 7) {
                        primeCount++;
                    }

                    if (digit % 2 == 0) {
                        evenCount++;
                    }
                    else {
                        oddCount++;
                    }

                    value = value / 10;
                }

                System.out.println("Prime Digits: " + primeCount);
                System.out.println("Even Digits: " + evenCount);
                System.out.println("Odd Digits: " + oddCount);

                break;


            // Q8. Arithmetic Progression
            case 8:

                System.out.print("Enter first term: ");
                int first = sc.nextInt();

                System.out.print("Enter common difference: ");
                int difference = sc.nextInt();

                System.out.print("Enter number of terms: ");
                int terms = sc.nextInt();

                if (terms <= 0) {
                    System.out.println("Invalid Number of Terms");
                    break;
                }

                int sum = 0;

                System.out.println("Arithmetic Progression:");

                for (int i = 1; i <= terms; i++) {

                    int current = first + (i - 1) * difference;

                    System.out.print(current + " ");

                    sum = sum + current;
                }

                System.out.println("\nSum: " + sum);

                break;


            default:

                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
