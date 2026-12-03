
public class Exception2 {
    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 5;

            int result = a / b;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");

        } finally {
            System.out.println("Program executed successfully.");
        }
    }
}
