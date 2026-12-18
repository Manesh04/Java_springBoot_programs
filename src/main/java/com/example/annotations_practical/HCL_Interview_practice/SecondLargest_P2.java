package com.example.annotations_practical.HCL_Interview_practice;

public class SecondLargest_P2 {

    public static void main(String[] args) {

        int[] arr = {10, 5, 8, 20, 15, 30, 1, 50};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first; // move previous largest in second
                first = num; // update largest number
            } else if (num > second && num != first) {
                second = num; // update 2nd largest number
            }
        }

        System.out.println("Second largest Number: " + second);
    }
}
