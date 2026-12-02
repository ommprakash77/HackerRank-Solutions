package arrays;

import java.util.ArrayList;
public class Array_to_ArrayList_in_Java {

    public static ArrayList<Integer> fillArrayList(int arr[]) {
        ArrayList<Integer> List = new ArrayList<Integer>();
        for(int i = 0; i < arr.length; i++) {
            List.add(arr[i]);
        }

        return List;
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 3};
        ArrayList<Integer> result = fillArrayList(arr);

        System.out.println(result);
    }
}