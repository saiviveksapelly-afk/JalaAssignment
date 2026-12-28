class Student {
    Student() {
        System.out.println("Default constructor");
    }
    Student(String name) {
        System.out.println("One-argument constructor: " + name);
    }
    Student(String name, int age) {
        System.out.println("Two-argument constructor: " + name + ", " + age);
    }
}

public class Program1 {
    public static void main(String[] args) {
        new Student();
        new Student("Asha");
        new Student("Ben", 20);
    }
}
