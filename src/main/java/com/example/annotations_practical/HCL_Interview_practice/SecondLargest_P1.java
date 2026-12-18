package com.example.annotations_practical.HCL_Interview_practice;

public class SecondLargest_P1 {

    public static void main(String[] args) {

        int[] arr = {10, 5, 8, 20, 15, 50};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        System.out.println("FIRST MIN_VALUE" + first);

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }

        System.out.println("Second largest Number: " + second);
    }
}
