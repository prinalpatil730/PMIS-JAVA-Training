class Container<T> {

    private T data;

    void add(T data) {
        this.data = data;
    }

    T display() {
        return data;
    }
}

public class Generic {

    public static void main(String[] args) {

        Container<Integer> obj = new Container<>();

        obj.add(100);

        Integer num = obj.display();

        System.out.println("Stored number: " + num);

        Container<String> obj2 = new Container<>();

        obj2.add("Java Programming");

        String str = obj2.display();

        System.out.println("Stored string: " + str);
    }
}