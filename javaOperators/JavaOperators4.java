package javaOperators;

public class JavaOperators4 {

    // Method to check whether two numbers are equal.
    public void checkEquality() {

        int a = 25;
        int b = 25;

        // Using the equal operator to compare two numbers.
        if (a == b) {

            System.out.println("Both numbers are equal");

        } else {

            System.out.println("Both numbers are not equal");

        }
    }

    public static void main(String[] args) {

        // Creating an object of the class.
        JavaOperators4 obj = new JavaOperators4();

        // Calling the checkEquality method.
        obj.checkEquality();
    }
}
