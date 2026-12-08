import java.util.*;
import java.util.stream.*;

public class Lambda4 {
    public static void main(String[] args) {

        List<String> list = List.of("Java", "Python", "Spring");

        System.out.println("Stream from a list:");
        list.stream().forEach(System.out::println);

        int[] arr = {10, 20, 30, 40};

        System.out.println("Stream from an array:");
        Arrays.stream(arr).forEach(System.out::println);

        System.out.println("Stream using Stream.of():");
        Stream.of("Apple", "Mango", "Banana").forEach(System.out::println);

        System.out.println("Numbers from 1 to 6:");
        IntStream.range(1, 7).forEach(System.out::println);
    }
}