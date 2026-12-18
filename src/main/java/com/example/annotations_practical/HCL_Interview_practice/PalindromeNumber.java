package com.example.annotations_practical.HCL_Interview_practice;

public class PalindromeNumber {

    public static void main(String[] args) {

        int num = 176671;
        int orignal = num;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10;// get last digit
            reversed = reversed * 10 + digit;// append digit
            num = num / 10;//remove last digit;
        }

        if (orignal == reversed) {
            System.out.println(orignal + " : Number is palindrome");
        } else {
            System.out.println(orignal + " : Number is not palindrome");
        }
    }
}
