import java.util.Random;
import java.util.function.*;

public class Supplier1 {
    public static void main(String[] args) {

        Supplier<String> generatePassword = () -> {
            Random random = new Random();
            int number = 1000 + random.nextInt(9000);
            return String.valueOf(number);
        };

        String password = generatePassword.get();

        System.out.println("Generated Password: " + password);
    }
}