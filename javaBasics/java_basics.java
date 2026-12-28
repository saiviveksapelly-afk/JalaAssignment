
public class java_basics {

    // 1. Creating a class, object, method and understanding method signature.

    // Instance variable
    String name = "Sapelly Sai Vivek";

    // Creating a method using the return type void.
    // Method signature: toPrint()
    public void toPrint() {
        System.out.println("Name: " + name);
    }


    // 2. Writing a program to print your name.
    public void printMyName() {
        System.out.println("Sapelly Sai Vivek");
    }


    // 3. Demonstrating single-line, multi-line and documentation comments.

    // This is a single-line comment.

    /*
       This is a multi-line comment.
       It can extend across multiple lines.
    */

    /**
     * This is a documentation comment.
     * It is used to generate documentation using Javadoc.
     */


    // 4. Declaring variables with different data types.
    public void dataTypes() {

        int age = 22;

        boolean isStudent = true;

        char grade = 'A';

        float percentage = 85.5f;

        double salary = 45000.75;

        System.out.println("Integer: " + age);
        System.out.println("Boolean: " + isStudent);
        System.out.println("Character: " + grade);
        System.out.println("Float: " + percentage);
        System.out.println("Double: " + salary);
    }


    // 5. Understanding local and instance variables
    // with the same name.

    int number = 100; // Instance variable

    public void variableScope() {

        int number = 50; // Local variable

        // Prints the local variable.
        System.out.println("Local variable: " + number);

        // 'this' refers to the current object's instance variable.
        System.out.println("Instance variable: " + this.number);
    }


    // 6. Creating a method to print your name
    // and calling it from the main method.

    public void displayName() {
        System.out.println("My name is Sapelly Sai Vivek");
    }


    // Main method: Execution starts here.
    public static void main(String[] args) {

        // Creating an object of the java_basics1 class.
        java_basics obj = new java_basics();


        // Exercise 1: Calling the method using an object.
        System.out.println("Exercise 1: Class, Object and Method");
        obj.toPrint();


        // Exercise 2: Printing your name.
        System.out.println("\nExercise 2: Print Your Name");
        obj.printMyName();


        // Exercise 3: Comments.
        System.out.println("\nExercise 3: Comments");
        System.out.println("Comments are written in the source code.");


        // Exercise 4: Different data types.
        System.out.println("\nExercise 4: Data Types");
        obj.dataTypes();


        // Exercise 5: Local and instance variables.
        System.out.println("\nExercise 5: Variable Scope");
        obj.variableScope();


        // Exercise 6: Calling a method from main.
        System.out.println("\nExercise 6: Method Calling");
        obj.displayName();

    }
}
