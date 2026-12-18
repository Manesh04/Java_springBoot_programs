package DSA.practice;

import java.util.HashSet;

public class MaxInArray_P2 {

    public static void main(String[] args) {

        int[] arr = {1, 10, 3, 4, 5, 6, 15, 30, 25, 31, 20, 31, 10, 50, 50, 1, 3};

        int max = 0;

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            if (max < arr[i]) {
                max = arr[i];
                arr[i] = max;
            }
        }

        //Find duplicate
        for (int num: arr){
            if (!seen.add(num)){
                duplicate.add(num);
            }
        }


        System.out.println("Max element: " + max);
        System.out.println("Duplicate: " + duplicate);

    }
}
