
class Shape {
    String color;

    Shape(String color) {
        this.color = color;
    }

    void displayColor() {
        System.out.println("Shape Color: " + color);
    }
}

class Circle extends Shape {

    Circle(String color) {
        super(color);
    }

    void drawCircle() {
        System.out.println("Drawing a " + color + " Circle");
    }
}

class Triangle extends Shape {

    Triangle(String color) {
        super(color);
    }

    void drawTriangle() {
        System.out.println("Drawing a " + color + " Triangle");
    }
}

public class hierarchical {
    public static void main(String[] args) {

        Circle c = new Circle("Red");
        Triangle t = new Triangle("Blue");

        c.displayColor();
        c.drawCircle();

        System.out.println();

        t.displayColor();
        t.drawTriangle();
    }
}
