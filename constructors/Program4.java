class Example {
    // Constructors cannot declare a return type. These are invalid:
    // int Example() { return 1; }
    // String Example() { return "text"; }
    // They would be methods, not constructors, and Java will not treat them
    // as constructors when an object is created.
    Example() {
        System.out.println("A valid constructor has no return type");
    }
}

public class Program4 {
    public static void main(String[] args) {
        new Example();
        System.out.println("Constructor return types are not allowed in Java.");
    }
}
