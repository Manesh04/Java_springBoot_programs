package NewgenSoftware.arrayExamples;

import java.util.HashMap;
import java.util.Map;

public class TwoSum_V2 {
//    17. Find two numbers whose sum equals a target.
//    2. Optimized Solution Using HashMap

    public static void main(String[] args) {

        int[] arr = {2, 7, 11, 15};
        int target = 9;

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            int complement = target - arr[i];

            if (map.containsKey(complement)) {
                System.out.println(
                        complement + " + " + arr[i] + " = " + target
                );
                return;
            }

            map.put(arr[i], i);
        }

        System.out.println("No pair found");
    }
}
