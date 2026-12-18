package com.example.annotations_practical.HCL_Interview_practice;

import java.util.HashSet;

public class FindDuplicateInArrayUsingSet_P2 {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 3, 6, 1, 5, 5, 5};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            if (!seen.add(arr[i])){
                duplicate.add(arr[i]);
            }
        }

        System.out.println("Duplicate elements: "+duplicate);
    }
}
