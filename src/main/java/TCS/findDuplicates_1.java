package TCS;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class findDuplicates_1 {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 4, 5,1,1,1};
//        duplicate(arr);
        duplicateCount(arr);
    }

//    public static void duplicate(int[] arr){
//        HashSet<Integer> set = new HashSet<>();
//        for (int num: arr){
//            if (!set.add(num)){
//                System.out.println("Duplicate: "+ num);
//            }
//
//        }
//    }

    public static void duplicateCount(int[] arr){
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : arr){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        for (Map.Entry<Integer, Integer> entry: map.entrySet()){
            if (entry.getValue()>1){
                System.out.println("Number :"+entry.getKey()+" appears: "+entry.getValue()+" times");
            }
        }
    }
}
