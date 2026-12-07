import java.util.*;

public class Listcode {

    public static void displayItems(List<?> items) {

        for (Object element : items) {
            System.out.println(element);
        }
    }

    public static void main(String[] args) {

        List<String> students = Arrays.asList("Rahul", "Priya", "Amit");

        List<Integer> ages = Arrays.asList(21, 25, 28);

        List<Double> salaries = Arrays.asList(25000.5, 35000.8);

        System.out.println("Students:");
        displayItems(students);

        System.out.println("\nAges:");
        displayItems(ages);

        System.out.println("\nSalaries:");
        displayItems(salaries);
    }
}