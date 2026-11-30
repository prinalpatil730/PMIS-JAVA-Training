
// Parent class
class Employee {
    String name;
    double salary = 30000;

    Employee(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
    }
}

// Child class
class SuperManager extends Employee {

    double salary = 60000;

    SuperManager(String name) {
        super(name);
    }

    void displaySalary() {

        System.out.println("Manager Name: " + name);
        System.out.println("Manager Salary: " + salary);

        System.out.println("Parent Employee Salary: " + super.salary);
    }
}

// Main class
public class SuperKeyword {

    public static void main(String[] args) {

        SuperManager manager = new SuperManager("Prinal");

        System.out.println("----- Manager Details -----");
        manager.displaySalary();

        System.out.println("\n----- Employee Details -----");
        manager.display();
    }
}
