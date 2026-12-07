import java.util.*;

public class Generic5 {

    static double calculateTotal(List<? extends Number> numbers) {

        double result = 0;

        for (Number num : numbers) {
            result += num.doubleValue();
        }

        return result;
    }

    public static void main(String[] args) {

        List<Integer> marks = List.of(10, 20, 30);

        List<Float> prices = List.of(2.5f, 3.5f, 4.5f);

        List<Double> values = List.of(5.5, 6.5, 7.5);

        System.out.println("Integer total: " + calculateTotal(marks));

        System.out.println("Float total: " + calculateTotal(prices));

        System.out.println("Double total: " + calculateTotal(values));
    }
}