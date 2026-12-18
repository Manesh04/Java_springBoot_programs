package NeetCode150_LeetCode;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSumSolution {


    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>(); // stores value -> index

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            // Check if complement already exists in the map
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            // Store the current number with its index
            map.put(nums[i], i);
        }

        // If no solution found (shouldn't happen as per problem statement)
        return new int[]{};
    }

    public static void main(String[] args) {
        // Example 1
        int[] nums1 = {2, 7, 11, 15};
        int target1 = 9;
        System.out.println("Example 1 Output: " + Arrays.toString(twoSum(nums1, target1)));

        // Example 2
        int[] nums2 = {3, 2, 4};
        int target2 = 6;
        System.out.println("Example 2 Output: " + Arrays.toString(twoSum(nums2, target2)));

        // Example 3
        int[] nums3 = {3, 3};
        int target3 = 6;
        System.out.println("Example 3 Output: " + Arrays.toString(twoSum(nums3, target3)));
    }
}
