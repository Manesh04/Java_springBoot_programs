package com.example.annotations_practical.HCL_Interview_practice;

public class PalindromeNumber_P5 {

    public static void main(String[] args) {

        int num = 556655;
        int orignal = num;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10; //get last digit
            reversed = reversed * 10 + digit;
            num = num / 10;
        }

        if (orignal == reversed) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

    }
}
