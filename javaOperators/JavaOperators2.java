package javaOperators;

public class JavaOperators2 {

    // Method to demonstrate increment and decrement operators.
    public void incrementDecrement() {

        int number = 10;

        System.out.println("Original Number: " + number);

        // Increment operator increases the value by 1.
        number++;
        System.out.println("After Increment: " + number);

        // Decrement operator decreases the value by 1.
        number--;
        System.out.println("After Decrement: " + number);
    }

    public static void main(String[] args) {

        // Creating an object of the class.
        JavaOperators2 obj = new JavaOperators2();

        // Calling the incrementDecrement method.
        obj.incrementDecrement();
    }
}
