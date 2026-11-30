
import java.util.*;

class Result {

    // Method to find second largest distinct element
    public static int secondLargest(int n, List<Integer> arr) {

        if (n < 2) {
            return -1;
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            int num = arr.get(i);

            if (num > largest) {

                secondLargest = largest;
                largest = num;

            } else if (num > secondLargest && num < largest) {

                secondLargest = num;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            return -1;
        }

        return secondLargest;
    }
}

public class Solution2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        List<Integer> arr = new ArrayList<>();

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr.add(sc.nextInt());
        }

        int result = Result.secondLargest(n, arr);

        System.out.println("Second largest element: " + result);

        sc.close();
    }
}
