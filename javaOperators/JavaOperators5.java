package javaOperators;

public class JavaOperators5 {

    // Method to demonstrate logical operators.
    public void logicalOperators() {

        int age = 22;
        boolean hasID = true;

        // Logical AND: Both conditions must be true.
        System.out.println("AND: " + (age >= 18 && hasID));

        // Logical OR: At least one condition must be true.
        System.out.println("OR: " + (age >= 18 || hasID));

        // Logical NOT: Reverses the boolean value.
        System.out.println("NOT: " + (!hasID));
    }

    public static void main(String[] args) {

        // Creating an object of the class.
        JavaOperators5 obj = new JavaOperators5();

        // Calling the logicalOperators method.
        obj.logicalOperators();
    }
}
