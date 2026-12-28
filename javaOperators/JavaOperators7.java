package javaOperators;

public class JavaOperators7 {

    // Method to find the smaller and larger numbers.
    public void smallerLargerNumber() {

        int a = 50;
        int b = 30;

        // Comparing both numbers.
        if (a > b) {

            System.out.println("Larger Number: " + a);
            System.out.println("Smaller Number: " + b);

        } else if (b > a) {

            System.out.println("Larger Number: " + b);
            System.out.println("Smaller Number: " + a);

        } else {

            System.out.println("Both numbers are equal");

        }
    }

    public static void main(String[] args) {

        // Creating an object of the class.
        JavaOperators7 obj = new JavaOperators7();

        // Calling the smallerLargerNumber method.
        obj.smallerLargerNumber();
    }
}
