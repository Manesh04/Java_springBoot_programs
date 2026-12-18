package com.example.annotations_practical.HCL_Interview_practice;

public class ReverseNumber_P3 {

    public static void main(String[] args) {

        int num = 12345;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10; // get last digit
            reversed = reversed * 10 + digit; //append digit in reversed variable
            num = num / 10; //remove last digit
        }

        System.out.println("Original Number: " + num);
        System.out.println("Reversed Number: " + reversed);
    }
}
