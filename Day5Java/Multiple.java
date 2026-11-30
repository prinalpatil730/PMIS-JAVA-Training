
// Interface 1
interface Mother {
    void cook();
    void love();
}

// Interface 2
interface Father {
    void work();
    void support();
}

// Child class implementing multiple interfaces
class Child implements Mother, Father {

    String name;

    Child(String name) {
        this.name = name;
    }

    @Override
    public void cook() {
        System.out.println("Mother teaches cooking.");
    }

    @Override
    public void love() {
        System.out.println("Mother gives love to " + name);
    }

    @Override
    public void work() {
        System.out.println("Father works hard for the family.");
    }

    @Override
    public void support() {
        System.out.println("Father supports " + name);
    }
}

// Main class
public class Multiple {
    public static void main(String[] args) {

        Child c = new Child("Rahul");

        System.out.println("----- Child using Child reference -----");
        c.cook();
        c.love();
        c.work();
        c.support();

        System.out.println("\n----- Child using Mother reference -----");
        Mother m = c;
        m.cook();
        m.love();

        System.out.println("\n----- Child using Father reference -----");
        Father f = c;
        f.work();
        f.support();
    }
}
