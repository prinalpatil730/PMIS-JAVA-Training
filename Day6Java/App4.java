class Student1 {
    String name;

    Student1(String name) {
        this.name = name;
    }

    void stucol() {
        System.out.println(name + " is studying at PVG College.");
    }
}

public class App4 {
    public static void main(String[] args) {
        Student1 s1 = new Student1("Prinal");
        s1.stucol();
    }
}