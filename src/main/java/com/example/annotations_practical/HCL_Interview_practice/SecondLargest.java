package com.example.annotations_practical.HCL_Interview_practice;

public class SecondLargest {

    //Approach 2: Without Sorting (Best for Interviews 🚀)

    public static void main(String[] args) {

        int[] arr = {10, 5, 8, 20, 15};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;  // move previous largest to second
                first = num;  // update largest
            } else if (num > second && num != first) {
                second = num;  // update second largest
            }
        }

        System.out.println("Second Largest Number: " + second);
    }
}
