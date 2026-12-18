package DSA.practice;

import java.util.HashMap;

public class TwoSum_P2 {

    public static void main(String[] args) {

        int[] numbers = {2, 4, 6, 5, 7};
        int target = 9;
        int [] result = twoSum(numbers, target);

        System.out.print("Indices: "+result[0]+","+result[1]);
    }

    public static int[] twoSum(int[] numbers, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < numbers.length; i++) {
            int compliment = target - numbers[i];
            if (map.containsKey(compliment)){
                return new int[]{map.get(compliment), i};
            }

            map.put(numbers[i], i);
        }

        return new int[]{};
    }
}
