package com.example.annotations_practical.HCL_Interview_practice;

import java.util.Arrays;

public class SecondLargestUsingSort {


    //Using Sorting (Easy to Understand)

    //Logic:
//
//Sort the array.
//
//The second last element is the second largest.
//
//        ✅ Simple
//❌ But not best for large datasets (sorting takes extra time).

    public static void main(String[] args) {

        int[] arr = {10, 5, 8, 20, 15};

        Arrays.sort(arr);

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        System.out.print("Second Largest Number: "+arr[arr.length-2]);
    }
}

