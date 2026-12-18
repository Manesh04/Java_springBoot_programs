package com.example.annotations_practical.HCL_Interview_practice;

public class PalindromeNumber_P6 {

    public static void main(String[] args) {

        int num = 112211;
        int orignal = num;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10; //get last digit
            reversed = num * 10 + digit; //append digit
            num = num / 10; //remove last digit
        }

        if (orignal == reversed){
            System.out.println("Palindrome");
        }else {
            System.out.println("Not palindrome");
        }

    }
}
