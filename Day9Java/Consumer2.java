import java.util.function.*;

public class Consumer2 {
    public static void main(String[] args) {

        Consumer<String> sendMessage = number -> {
            System.out.println("Sending verification code to: " + number);
        };

        sendMessage.accept("9876543210");
    }
}