package array;

import java.util.Arrays;

public class ArraySort {
    public static void main(String[] args) {
        int[] arr = {45, 12, 78, 34, 23, 56};

        System.out.println("Original array: " + Arrays.toString(arr));

        Arrays.sort(arr);

        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
