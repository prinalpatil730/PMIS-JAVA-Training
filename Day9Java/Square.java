import java.util.function.*;

public class Square {
    public static void main(String[] args) {

        Function<Double, Double> getCube = number -> number * number * number;

        System.out.println("Cube of 3: " + getCube.apply(3.0));
        System.out.println("Cube of 5: " + getCube.apply(5.0));
    }
}