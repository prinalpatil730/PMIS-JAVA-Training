class Battery {
    int capacity;

    Battery(int capacity) {
        this.capacity = capacity;
    }
}

class Camera {
    int megapixels;

    Camera(int megapixels) {
        this.megapixels = megapixels;
    }
}

class Phone {
    String brand;
    Battery battery;
    Camera camera;

    Phone(String brand, Battery battery, Camera camera) {
        this.brand = brand;
        this.battery = battery;
        this.camera = camera;
    }

    void snapPicture() {
        System.out.println("Phone Brand: " + brand);
        System.out.println("Battery Capacity: " + battery.capacity + " mAh");
        System.out.println("Camera: " + camera.megapixels + " MP");
        System.out.println(brand + " is capturing a picture!");
    }
}

public class App3 {
    public static void main(String[] args) {

        Battery b1 = new Battery(5000);
        Camera c1 = new Camera(200);

        Phone p1 = new Phone("Samsung", b1, c1);

        p1.snapPicture();
    }
}