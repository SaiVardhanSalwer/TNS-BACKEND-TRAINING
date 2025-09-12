package array;

public class ArrayMinMax {
    public static void main(String[] args) {
        int[] arr = {12, 5, 8, 34, 7, 19};

        int min = arr[0];
        int max = arr[0];

        for (int num : arr) {
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }

        System.out.println("Minimum element: " + min);
        System.out.println("Maximum element: " + max);
    }
}
