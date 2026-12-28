class CurrentClass {
    private String name = "Maya";
    private int age = 21;
    void printMembers() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}

public class Program1 {
    public static void main(String[] args) {
        // The current object prints its own members; no separate object is needed inside the method.
        new CurrentClass().printMembers();
    }
}
