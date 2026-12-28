package loops;

import java.util.Scanner;

public class Program3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        // Equal operator
        System.out.println("Equal: " + (a == b));

        // Not equal operator
        System.out.println("Not Equal: " + (a != b));

        sc.close();
    }
}
