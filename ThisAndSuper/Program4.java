class CurrentClass {
    private String name;
    private int age;
    CurrentClass() {
        this("Asha", 20);
    }
    CurrentClass(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Argument constructor: " + this.name + ", " + this.age);
    }
}

public class Program4 {
    public static void main(String[] args) {
        new CurrentClass();
    }
}
