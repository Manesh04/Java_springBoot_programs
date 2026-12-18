package com.example.annotations_practical.HCL_Interview_practice;

public class PalindromeNumber_P3 {

    public static void main(String[] args) {

        int num = 1221;
        int original = num;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10; //get last digit
            reversed = reversed * 10 + digit; //append last digit on reversed variable
            num = num / 10; // remove last digit from num variable
        }

        if (original == reversed) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
