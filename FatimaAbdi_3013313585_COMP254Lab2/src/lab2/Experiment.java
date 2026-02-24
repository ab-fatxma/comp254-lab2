
/*
 Student Name: Fatima Abdi
 Student ID: 3013313585
 Course: COMP-254
 Lab: Assignment #2 – Algorithm Analysis
*/

package lab2;

import java.util.Random;

public class Experiment {

    public static void main(String[] args) {

        int[] sizes = {100, 500, 1000, 2000};

        for (int n : sizes) {
            double[] data = new double[n];
            for (int i = 0; i < n; i++) {
                data[i] = i;
            }

            long start = System.nanoTime();
            PrefixAverage.prefixAverage1(data);
            long end = System.nanoTime();
            System.out.println("prefixAverage1 n=" + n + " time=" + (end - start));

            start = System.nanoTime();
            PrefixAverage.prefixAverage2(data);
            end = System.nanoTime();
            System.out.println("prefixAverage2 n=" + n + " time=" + (end - start));
        }

        Random rand = new Random();
        int n = 1000;

        while (true) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = rand.nextInt();
            }

            long start = System.currentTimeMillis();
            Uniqueness.unique1(arr);
            long end = System.currentTimeMillis();

            if (end - start > 60000) {
                break;
            }
            n *= 2;
        }

        System.out.println("unique1 max n under 1 minute: " + n);
    }
}
