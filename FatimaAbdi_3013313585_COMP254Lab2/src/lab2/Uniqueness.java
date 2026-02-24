
/*
 Student Name: Fatima Abdi
 Student ID: 3013313585
 Course: COMP-254
 Lab: Assignment #2 – Algorithm Analysis
*/

package lab2;

import java.util.Arrays;

public class Uniqueness {

    public static boolean unique1(int[] data) {
        int n = data.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (data[i] == data[j])
                    return false;
            }
        }
        return true;
    }

    public static boolean unique2(int[] data) {
        Arrays.sort(data);
        for (int i = 0; i < data.length - 1; i++) {
            if (data[i] == data[i + 1])
                return false;
        }
        return true;
    }
}
