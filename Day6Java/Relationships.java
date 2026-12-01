class Engine {
    void start() {
        System.out.println("Engine started successfully!");
    }
}

class Car {
    private Engine engine;

    Car() {
        this.engine = new Engine();
    }

    void drive() {
        engine.start();
        System.out.println("BMW is driving on the road...");
    }
}

public class Relationships {
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.drive();
    }
}