package OMFYS_GROUP;

import java.util.HashSet;
import java.util.Set;

public class DuplicateElements {

    public static void main(String[] args) {

        int [] arr ={1,2,3,4,5,1,2,6,3};

        //Variation 1 using two loops and checking every elements

//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i+1; j < arr.length; j++) {
//
//                if (arr[i] == arr[j]){
//                    System.out.print(arr[i]+" ");
//                    break;
//                }
//            }
//        }


        //2 Variation using Set

        Set<Integer> set = new HashSet<>();

        for (int num: arr){
            if (!set.add(num)){
                System.out.println("Duplicate: "+num);
            }
        }
    }
}
