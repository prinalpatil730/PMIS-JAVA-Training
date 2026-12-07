class DataPair<K, V> {
    private K key;
    private V value;

    DataPair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    K getKey() {
        return key;
    }

    V getValue() {
        return value;
    }
}

public class Generic2 {
    public static void main(String[] args) {

        DataPair<String, Integer> obj =
                new DataPair<>("Salary", 25000);

        String name = obj.getKey();
        Integer amount = obj.getValue();

        System.out.println(name + " : " + amount);
    }
}