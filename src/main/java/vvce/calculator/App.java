
package vvce.calculator;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        App app = new App();
        Scanner sc = new Scanner(System.in);
        boolean run = true;

        while (run) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            System.out.println("Addition: " + (a + b));
            System.out.println("Subtraction: " + (a - b));

            run = false;
        }
        sc.close();
    }
}
