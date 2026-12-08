import java.util.*;
import java.util.stream.*;

public class Lambda6 {
    public static void main(String[] args) {

        List<Integer> nums = List.of(10, 15, 20, 25, 30, 35);

        List<Integer> res = nums.stream()
                .map(n -> n * 3)
                .collect(Collectors.toList());

        System.out.println("Original List: " + nums);
        System.out.println("Tripled Numbers: " + res);
    }
}