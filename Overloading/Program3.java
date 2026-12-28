public class Program3 {
    static void display(int value) {
        System.out.println("Value: " + value);
    }

    // This second declaration is illegal in Java because its method signature
    // is identical to display(int) above:
    // static void display(int anotherValue) { }
    // Parameter names and return type do not distinguish overloads.

    public static void main(String[] args) {
        display(10);
        System.out.println("Two methods with the same name and identical parameter types/count cannot coexist.");
    }
}
