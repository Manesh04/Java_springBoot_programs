package com.example.annotations_practical.HCL_Interview_practice;

public class SecondLargestWithDuplicates {

    public static void main(String[] args) {


        int[] arr = {10, 20, 20, 15, 8,30, 5};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first; //move previous largest number in second
                first = num; //update the largest
            } else if (num > second && num < first) {
                second = num;
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Not second largest Number: " + second);
        } else {
            System.out.println("Second largest Number is: " + second);
        }
    }
}
