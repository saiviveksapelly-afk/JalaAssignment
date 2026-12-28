package loops;

import java.util.Scanner;

public class Program8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int temp = num;

        int digits = 0;
        int sum = 0;

        if (num < 0) {
            System.out.println("Not an Armstrong number");
            sc.close();
            return;
        }

        // Count the total number of digits
        do {
            digits++;
            temp = temp / 10;
        } while (temp != 0);

        temp = num;

        // Extract digits and calculate their powers
        while (temp != 0) {

            int digit = temp % 10;

            sum += (int) Math.pow(digit, digits);

            temp = temp / 10;
        }

        // Compare calculated sum with original number
        if (sum == original) {

            System.out.println("Armstrong number");

        } else {

            System.out.println("Not an Armstrong number");
        }

        sc.close();
    }
}
