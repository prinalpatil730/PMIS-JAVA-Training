
import java.util.Scanner;

class Result {

    // Method to calculate factorial of a digit
    public static int factorial(int digit) {
        int fact = 1;

        for (int i = 1; i <= digit; i++) {
            fact = fact * i;
        }

        return fact;
    }

    // Method to check Special Number
    public static int isSpecialNumber(int n) {

        int original = n;
        int sum = 0;

        while (n > 0) {

            // Extract last digit
            int digit = n % 10;

            // Calculate factorial
            sum = sum + factorial(digit);

            // Remove last digit
            n = n / 10;
        }

        return (sum == original) ? 1 : 0;
    }
}

public class Solution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int result = Result.isSpecialNumber(n);

        if (result == 1) {
            System.out.println("It is a Special Number.");
        } else {
            System.out.println("It is not a Special Number.");
        }

        sc.close();
    }
}
