package arrays;

import java.util.Arrays;
public class Decrement_Array_Values_by_1 {

    public static int[] decrementArray(int[] arr, int n) {
        for (int i = 0; i < n; i++) {
            arr[i]--;
        }
        return arr;
    }

    public static void main(String[] args) {

        int[] arr = {5, 8, 3, 10};
        int n = arr.length;
        int[] result = decrementArray(arr, n);

        System.out.println(Arrays.toString(result));
    }
}