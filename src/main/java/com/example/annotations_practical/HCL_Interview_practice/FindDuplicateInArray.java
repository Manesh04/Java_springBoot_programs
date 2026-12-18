package com.example.annotations_practical.HCL_Interview_practice;

public class FindDuplicateInArray {

    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 4, 1, 5, 2};

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + " ");
                    break;
                }
            }
        }
    }
}
