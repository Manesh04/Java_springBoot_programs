package com.example.annotations_practical.HCL_Interview_practice;

public class SecondLargest_P3 {

    public static void main(String[] args) {

        int[] arr = {10, 5, 9, 8, 20};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;  // move previous largest to second
                first = num;  // update largest Number
            } else if (num > second && num != first) {
                second = num;
            }
        }

        System.out.println("Second largest Number: " + second);
    }
}
