
// Parent class
class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
    }
}

// Child class
class Manager extends Employee {
    String department;

    Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Department: " + department);
        System.out.println("Role: Manager");
    }

    void conductMeeting() {
        System.out.println(name + " is conducting a meeting.");
    }
}

// Main class
public class MainApp {
    public static void main(String[] args) {

        Employee e = new Employee("Rahul", 400000);
        Manager m = new Manager("Diksha", 1000000, "IT");

        System.out.println("----- Employee Details -----");
        e.displayDetails();

        System.out.println("\n----- Manager Details -----");
        m.displayDetails();
        m.conductMeeting();
    }
}
