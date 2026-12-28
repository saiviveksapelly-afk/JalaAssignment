public class Program7 {
    static void staticMethod() {
        System.out.println("Static method called.");
    }
    void instanceMethod() {
        System.out.println("Instance method called.");
    }
    public static void main(String[] args) {
        staticMethod();
        Program7 object = new Program7();
        object.instanceMethod();
    }
}
