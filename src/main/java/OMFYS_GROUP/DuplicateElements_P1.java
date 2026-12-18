package OMFYS_GROUP;

import java.util.HashSet;
import java.util.Set;

public class DuplicateElements_P1 {

    public static void main(String[] args) {

        int [] arr = {1,2,3,4,5,3,4,6,7,8,5};

//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i+1; j < arr.length; j++) {
//
//                if (arr[i] == arr[j]){
//                    System.out.print(arr[i]+" ");
//                }
//            }
//
//        }

        Set<Integer> set = new HashSet<>();

        for (int num : arr){
            if (!set.add(num)){
                System.out.println("Duplicate: "+num);
            }
        }
    }
}
