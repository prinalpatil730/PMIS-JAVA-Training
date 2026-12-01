abstract class Shape {
    String color;

    void setColor(String color) {
        this.color = color;
    }

    String getcolor() {
        return color;
    }

    abstract double calculateArea();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double calculateArea() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    double calculateArea() {
        return length * width;
    }
}

public class Main {
    public static void main(String[] args) {

        Shape s1 = new Circle(5.5);
        s1.setColor("Red");

        System.out.println("Circle");
        System.out.println("Colour: " + s1.getcolor());
        System.out.println("Area: " + s1.calculateArea());

        Shape s2 = new Rectangle(12, 6);
        s2.setColor("Green");

        System.out.println("\nRectangle");
        System.out.println("Colour: " + s2.getcolor());
        System.out.println("Area: " + s2.calculateArea());
    }
}