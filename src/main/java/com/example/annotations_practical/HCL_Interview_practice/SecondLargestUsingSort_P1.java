package com.example.annotations_practical.HCL_Interview_practice;

import java.util.Arrays;

public class SecondLargestUsingSort_P1 {

    public static void main(String[] args) {

        int [] arr = {10, 8, 5, 20, 15, 19, 30};

        Arrays.sort(arr);

        System.out.println("Second Largest Number: "+ arr[arr.length-2]);
    }
}
