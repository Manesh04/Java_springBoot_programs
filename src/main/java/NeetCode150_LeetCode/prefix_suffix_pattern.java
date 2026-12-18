package NeetCode150_LeetCode;

import java.util.Arrays;

public class prefix_suffix_pattern {
    public static void main(String[] args) {
        int[] num1 = {1,2,3,4};
        int[] num2 = {-1,1,0,-3,3};

        System.out.println(Arrays.toString(productExceptSelf(num1)));
        System.out.println(Arrays.toString(productExceptSelf(num2)));
    }

    private static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        //step 1: prefix products
        answer[0] = 1; //nothing before first element
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i-1] * nums[i-1];
        }

        //step 2: suffix product
        int suffix = 1;
        for (int i = n-1; i >= 0 ; i--) {
            answer[i] = answer[i] * suffix;
            suffix *= nums[i];
        }

        return answer;
    }
}
