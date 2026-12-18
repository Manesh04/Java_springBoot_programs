package sarvatra_prepration.practice;

import java.util.HashSet;

public class FindDuplicateInArray_P1 {

    public static void main(String[] args) {

        int [] arr = {1,2,3,1,2};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num: arr){
            if (!seen.add(num)){
                duplicates.add(num);
            }
        }

        System.out.println("Duplicate: "+duplicates);
    }
}
