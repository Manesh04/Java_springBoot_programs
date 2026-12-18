package com.example.annotations_practical.HCL_Interview_practice;

public class ReverseNumber {

    public static void main(String[] args) {

        int num = 12345;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10; //get last digit
            reversed = reversed * 10 + digit; //Append digit
            num = num / 10;   //Remove last digit
        }

        System.out.println("Reverse Number: " +reversed);
    }
}
