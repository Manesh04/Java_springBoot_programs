package DSA.practice;

import java.util.HashMap;

public class TwoSum_P3 {

    public static void main(String[] args) {

        int [] arr = {2,5,7,3,10};
        int target = 9;
        int [] result = twoSum(arr, target);

        System.out.print("Indices: "+result[0]+","+result[1]);
    }

    public static int[] twoSum(int[] arr, int target){

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            int compliment = target - arr[i];
            if (map.containsKey(compliment)){
                return new int[]{map.get(compliment), i};
            }

            map.put(arr[i], i);
        }

        return new int[]{};
    }
}
