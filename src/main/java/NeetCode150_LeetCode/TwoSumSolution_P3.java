package NeetCode150_LeetCode;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSumSolution_P3 {

    public static void main(String[] args) {

        int[] num = {3, 2, 4};
        int target = 6;

        System.out.println(Arrays.toString(twoSum(num, target)));
    }

    public static int[] twoSum(int[] num, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < num.length; i++) {
            int complement = target - num[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(num[i], i);
        }

        return new int[]{};
    }
}
