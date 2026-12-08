import java.util.function.Predicate;

public class Predicate1 {
    public static void main(String[] args) {

        Predicate<Integer> isEligible = marks -> marks >= 60;

        System.out.println("Marks: 75 - Eligible: " + isEligible.test(75));
        System.out.println("Marks: 45 - Eligible: " + isEligible.test(45));
    }
}