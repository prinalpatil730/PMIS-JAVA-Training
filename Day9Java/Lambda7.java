import java.util.*;
import java.util.stream.*;

public class Lambda7 {
    public static void main(String[] args) {

        List<Integer> nums = List.of(15, 8, 25, 3, 12, 7);

        List<String> words = List.of("mango", "kiwi", "orange", "grapes");

        List<String> byLength = words.stream()
                .sorted((a, b) -> Integer.compare(a.length(), b.length()))
                .collect(Collectors.toList());

        List<Integer> res = nums.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println("Original Numbers: " + nums);
        System.out.println("Numbers in Descending Order: " + res);

        System.out.println("Original Words: " + words);
        System.out.println("Words Sorted by Length: " + byLength);
    }
}