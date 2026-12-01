class Car {
    String brand = "BMW";
    int speed = 120;

    void drive() {
        System.out.println(brand + " is driving.");
        System.out.println("Speed: " + speed + " km/h");
    }
}

public class App {
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.drive();
    }
}