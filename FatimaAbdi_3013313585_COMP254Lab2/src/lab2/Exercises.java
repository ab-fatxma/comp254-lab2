
/*
 Student Name: Fatima Abdi
 Student ID: 3013313585
 Course: COMP-254
 Lab: Assignment #2 – Algorithm Analysis
*/

package lab2;

public class Exercises {

    // example1: single loop
    // Time Complexity: O(n)
    public static void example1(int n) {
        for (int i = 0; i < n; i++) {
            System.out.println(i);
        }
    }

    // example2: nested loops
    // Time Complexity: O(n^2)
    public static void example2(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(i + j);
            }
        }
    }

    // example3: divide by 2 loop
    // Time Complexity: O(log n)
    public static void example3(int n) {
        while (n > 1) {
            n = n / 2;
        }
    }

    // example4: two separate loops
    // Time Complexity: O(n)
    public static void example4(int n) {
        for (int i = 0; i < n; i++) {}
        for (int j = 0; j < n; j++) {}
    }

    // example5: triple nested loops
    // Time Complexity: O(n^3)
    public static void example5(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {}
            }
        }
    }
}
