package com.example.annotations_practical.HCL_Interview_practice;

public class SecondLargestWithDuplicates_P1 {

    public static void main(String[] args) {

        int[] arr = {10, 5, 12, 15, 10, 10};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first; //move previous largest number to second
                first = num; // update largest number
            } else if (num > second && num < first) {
                second = num;
            }
        }
        System.out.println("Second largest Number: " + second);
    }
}
