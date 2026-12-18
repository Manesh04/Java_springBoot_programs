package NeetCode150_LeetCode;

import java.util.Arrays;

public class TwoSumSolution_P2 {

    public static void main(String[] args) {

        int [] num = {2,11,15};
        int target = 9;

        System.out.println(Arrays.toString(twoSum(num, target)));
    }


    public static int [] twoSum(int [] num, int target){

        for (int i = 0; i < num.length; i++) {
            for (int j = i+1; j < num.length; j++) {
                if (num[i] + num[j] == target){
                    return new int[]{i,j};
                }
            }
        }

        return new int[]{};
    }
}
