public class Program5 {
    static int calculate(int value) {
        return value * 2;
    }

    // This declaration is illegal even though its return type differs:
    // static double calculate(int value) { return value / 2.0; }
    // Java does not use return type alone to distinguish overloaded methods.

    public static void main(String[] args) {
        System.out.println("calculate(6) = " + calculate(6));
        System.out.println("Overloading by return type alone is not allowed in Java.");
    }
}
