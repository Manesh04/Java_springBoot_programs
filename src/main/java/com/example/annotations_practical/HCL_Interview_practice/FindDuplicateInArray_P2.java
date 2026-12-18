package com.example.annotations_practical.HCL_Interview_practice;

public class FindDuplicateInArray_P2 {

    public static void main(String[] args) {

        int [] arr={1,2,3,4,5,4,2};

        System.out.print("Duplicate elements: ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length ; j++) {
                if (arr[i]==arr[j]){
                    System.out.print(arr[i]+" ");
                    break;
                }
            }
        }
    }
}
