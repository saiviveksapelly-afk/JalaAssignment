package javaOperators;

public class JavaOperators6 {

    // Method to demonstrate relational operators.
    public void relationalOperators() {

        int a = 20;
        int b = 10;

        // Less than operator.
        System.out.println("Less Than: " + (a < b));

        // Less than or equal to operator.
        System.out.println("Less Than or Equal: " + (a <= b));

        // Greater than operator.
        System.out.println("Greater Than: " + (a > b));

        // Greater than or equal to operator.
        System.out.println("Greater Than or Equal: " + (a >= b));
    }

    public static void main(String[] args) {

        // Creating an object of the class.
        JavaOperators6 obj = new JavaOperators6();

        // Calling the relationalOperators method.
        obj.relationalOperators();
    }
}
