class Pen {
    String color;
    String type = "ball";

    public void write() {
        System.out.println("writing something");
    }

    public void printColor() {
        System.out.println(this.color);
    }
}

class Student {
    String name;
    int age;

    // parametrized constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void printName() {
        System.out.println(this.name);
        System.out.println(this.age);
    }
}

public class OOP {
    public static void main(String[] args) {
        // Pen pen1 = new Pen();
        // pen1.color = "blue";
        // pen1.type = "gel";
        // pen1.write();

        // Pen pen2 = new Pen();

        // System.out.println(pen1.color);
        // System.out.println(pen1.type);
        // System.out.println(pen2.type);

        Student s1 = new Student("Raj", 25);
        // s1.name = "sudhu";
        // s1.age = 21;
        s1.printName();
    }
}
