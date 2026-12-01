class Address {
    String city;
    String state;
    int pincode;

    Address(String city, String state, int pincode) {
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }
}

class Student {
    String name;
    int rollNo;
    Address address;

    Student(String name, int rollNo, Address address) {
        this.name = name;
        this.rollNo = rollNo;
        this.address = address;
    }

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("City: " + address.city);
        System.out.println("State: " + address.state);
        System.out.println("Pincode: " + address.pincode);
    }
}

public class App2 {
    public static void main(String[] args) {

        Address a1 = new Address("Pune", "Maharashtra", 411001);

        Student s1 = new Student("Prinal", 101, a1);

        s1.displayDetails();
    }
}