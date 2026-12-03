
import java.util.Scanner;

public class Exception3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        sc.close();

        if (age < 0) {
            throw new IllegalArgumentException(
                "Error: Age cannot be negative."
            );
        }

        System.out.println("Your age is: " + age);
        System.out.println("Program completed successfully.");
    }
}
