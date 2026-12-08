import java.util.*;
import java.util.stream.*;

public class Lambda5 {
    public static void main(String[] args) {

        List<Integer> nums = List.of(10, 25, 15, 4, 30, 8, 2);

        List<Integer> result = nums.stream()
                .filter(n -> n <= 15)
                .collect(Collectors.toList());

        System.out.println("Original List: " + nums);
        System.out.println("Numbers less than or equal to 15: " + result);
    }
}