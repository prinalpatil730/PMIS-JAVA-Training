class Student1 {
    String name;
    static String collegeName = "COEP Pune";

    Student1(String name) {
        this.name = name;
    }

    void stucol() {
        System.out.println(name + " is studying at " + collegeName + ".");
    }
}