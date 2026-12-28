package loops;

import java.util.Scanner;

public class Program4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the limit: ");
        int n = sc.nextInt();

        System.out.println("Even Numbers:");

        for (int i = 1; i <= n; i++) {

            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        System.out.println("Odd Numbers:");

        for (int i = 1; i <= n; i++) {

            if (i % 2 != 0) {
                System.out.println(i);
            }
        }

        sc.close();
    }
}
