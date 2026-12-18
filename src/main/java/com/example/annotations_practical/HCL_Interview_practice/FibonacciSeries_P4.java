package com.example.annotations_practical.HCL_Interview_practice;

public class FibonacciSeries_P4 {

    public static void main(String[] args) {

        int n1 = 0;
        int n2 = 1;
        int n3;

        System.out.print(n1 + " " + n2);  //0-1,
        for (int i = 2; i < 10; i++) {//2,3,4,5,6,7,8,9
            n3 = n1 + n2; // 1,2,3,5, 8,13,21,34

            System.out.print(" " + n3); //1,2,3,5,8,13,21,34

            n1 = n2; //1,1,2  3,5,8, 13,21,
            n2 = n3;//1,2, 3, 5, 8,13,21,34
        }
    }
}
