class Battery {
    int capacitymah;

    Battery(int capacitymah) {
        this.capacitymah = capacitymah;
    }

    void drain() {
        System.out.println("Battery is in use.");
        System.out.println("Remaining capacity: " + (capacitymah - 150) + " mAh");
    }
}

class Camera {
    int pix;

    Camera(int pix) {
        this.pix = pix;
    }

    void takePhoto() {
        System.out.println("Click! Photo captured with " + pix + " MP camera.");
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
        System.out.println("[" + brand + "] is ready.");
        camera.takePhoto();
        battery.drain();
    }
}

public class Relationships3 {
    public static void main(String[] args) {
        Battery b1 = new Battery(5000);
        Camera c1 = new Camera(108);

        Phone p1 = new Phone("Samsung", b1, c1);
        p1.snapPicture();
    }
}