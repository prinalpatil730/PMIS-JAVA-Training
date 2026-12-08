import java.util.*;
import java.util.stream.*;

public class Lambda3 {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(10, 15, 20, 25, 30, 35);

        List<Integer> res = nums.stream()
                .filter(n -> n % 2 != 0)
                .map(n -> n * n)
                .collect(Collectors.toList());

        System.out.println("Original List: " + nums);
        System.out.println("Squared Odd Numbers: " + res);
    }
}