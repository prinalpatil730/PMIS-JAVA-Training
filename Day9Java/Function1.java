import java.util.function.*;

public class Function1 {
    public static void main(String[] args) {

        Function<String, Integer> countVowels = word -> {
            int count = 0;

            for (char ch : word.toLowerCase().toCharArray()) {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    count++;
                }
            }

            return count;
        };

        System.out.println(countVowels.apply("Education"));
        System.out.println(countVowels.apply("Java"));
    }
}