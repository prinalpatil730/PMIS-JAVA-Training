class Container<T> {

    private T data;

    public void store(T data) {
        this.data = data;
    }

    public T retrieve() {
        return data;
    }
}

public class Generic6 {

    public static void main(String[] args) {

        Container<String> laptop = new Container<>();
        laptop.store("HP Laptop");

        Container<Integer> cost = new Container<>();
        cost.store(55000);

        System.out.println("Laptop: " + laptop.retrieve());
        System.out.println("Cost: " + cost.retrieve());
    }
}