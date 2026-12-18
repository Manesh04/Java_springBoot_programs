package com.example.annotations_practical.HCL_Interview_practice;

import java.util.HashSet;

public class FindDuplicateInArrayUsingSet_P4 {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 2, 3, 5, 6};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();

        for (int num : arr){
            if (!seen.add(num)){
                duplicate.add(num);
            }
        }

        System.out.println("Duplicate elements: "+duplicate);
    }
}
