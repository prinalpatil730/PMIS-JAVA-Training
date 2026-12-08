import java.util.function.*;

public class Consumer1 {
    public static void main(String[] args) {

        Consumer<String> printName = name -> System.out.println("Name: " + name);

        printName.accept("Prinal");
    }
}