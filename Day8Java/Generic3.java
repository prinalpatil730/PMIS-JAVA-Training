class Helper {

    static <T> void displayMultiple(T data) {
        System.out.println(data);
        System.out.println(data);
    }

    static <T> T getSecond(T first, T second) {
        return second;
    }
}

public class Generic3 {

    public static void main(String[] args) {

        Helper.displayMultiple(250);

        System.out.println(Helper.getSecond("Java", "Spring Boot"));
    }
}