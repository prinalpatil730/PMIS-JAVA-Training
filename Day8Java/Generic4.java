class Storage<T> {

    private T data;

    void addItem(T data) {
        this.data = data;
    }

    T getItem() {
        return data;
    }
}

public class Generic4 {

    public static void main(String[] args) {

        Storage<String> box1 = new Storage<>();
        box1.addItem("Java Programming Book");

        System.out.println("String storage contains: " + box1.getItem());

        Storage<Integer> box2 = new Storage<>();
        box2.addItem(4567);
        box2.addItem(9876);

        System.out.println("Integer storage contains: " + box2.getItem());
    }
}