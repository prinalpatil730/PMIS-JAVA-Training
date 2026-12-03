
public class Wrapper2 {
    public static void main(String[] args) {

        String text = "Addison@0109";

        int upper = 0;
        int lower = 0;
        int digit = 0;
        int symbol = 0;

        for (char ch : text.toCharArray()) {

            if (Character.isUpperCase(ch)) {
                upper++;

            } else if (Character.isLowerCase(ch)) {
                lower++;

            } else if (Character.isDigit(ch)) {
                digit++;

            } else {
                symbol++;
            }
        }

        System.out.println("Original String: " + text);
        System.out.println("Uppercase letters: " + upper);
        System.out.println("Lowercase letters: " + lower);
        System.out.println("Digits: " + digit);
        System.out.println("Special characters: " + symbol);
    }
}
