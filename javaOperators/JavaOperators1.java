package javaOperators;
public class JavaOperators1 {

    // Method to demonstrate arithmetic operators.
    public void arithmeticOperators() {

        int a = 20;
        int b = 10;

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
    }

    public static void main(String[] args) {

        // Creating an object of the class.
        JavaOperators1 obj = new JavaOperators1();

        // Calling the arithmeticOperators method.
        obj.arithmeticOperators();
    }
}
