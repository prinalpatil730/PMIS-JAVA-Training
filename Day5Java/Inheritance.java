
// Parent class
class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " is eating food.");
    }
}

// Child class
class Dog extends Animal {

    Dog(String name) {
        super(name);
    }

    void bark() {
        System.out.println(name + " is barking: Woof Woof!");
    }

    void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

// Main class
public class Inheritance {

    public static void main(String[] args) {

        Dog myDog = new Dog("Tommy");

        myDog.eat();
        myDog.bark();
        myDog.sleep();
    }
}
