
// Parent class
class Employee {
    String name;
    double salary;

    // Constructor
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Display employee details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

// Child class
class Manager extends Employee {
    String department;

    // Constructor
    Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    // Method overriding
    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Department: " + department);
        System.out.println("Role: Manager");
    }
}

// Main class
public class Code1 {
    public static void main(String[] args) {

        Manager manager = new Manager(
            "Prinal",
            50000,
            "IT"
        );

        manager.displayDetails();
    }
}
