
public class Wrapper {
    public static void main(String[] args) {

        String numbers = "10, 20, 30";

        int sum = 0;

        String[] arr = numbers.split(",");

        for (String num : arr) {
            int value = Integer.parseInt(num.trim());
            sum = sum + value;
        }

        System.out.println("Numbers: " + numbers);
        System.out.println("Sum of numbers: " + sum);
    }
}
