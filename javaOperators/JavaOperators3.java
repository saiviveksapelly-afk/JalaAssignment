package javaOperators;

public class JavaOperators3 {

    // Method to demonstrate equal and not equal operators.
    public void equalNotEqualOperators() {

        int a = 10;
        int b = 20;

        // Equal operator checks whether both values are equal.
        System.out.println("Equal: " + (a == b));

        // Not equal operator checks whether values are different.
        System.out.println("Not Equal: " + (a != b));
    }

    public static void main(String[] args) {

        // Creating an object of the class.
        JavaOperators3 obj = new JavaOperators3();

        // Calling the method.
        obj.equalNotEqualOperators();
    }
}
