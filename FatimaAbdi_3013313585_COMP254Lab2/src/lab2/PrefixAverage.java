
/*
 Student Name: Fatima Abdi
 Student ID: 3013313585
 Course: COMP-254
 Lab: Assignment #2 – Algorithm Analysis
*/

package lab2;

public class PrefixAverage {

    public static double[] prefixAverage1(double[] x) {
        int n = x.length;
        double[] a = new double[n];
        for (int i = 0; i < n; i++) {
            double total = 0;
            for (int j = 0; j <= i; j++) {
                total += x[j];
            }
            a[i] = total / (i + 1);
        }
        return a;
    }

    public static double[] prefixAverage2(double[] x) {
        int n = x.length;
        double[] a = new double[n];
        double total = 0;
        for (int i = 0; i < n; i++) {
            total += x[i];
            a[i] = total / (i + 1);
        }
        return a;
    }
}
