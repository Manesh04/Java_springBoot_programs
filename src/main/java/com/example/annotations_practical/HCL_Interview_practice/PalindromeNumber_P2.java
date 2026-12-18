package com.example.annotations_practical.HCL_Interview_practice;

public class PalindromeNumber_P2 {

    public static void main(String[] args) {

        int num= 121;
        int original = num;
        int reversed = 0;

        while (num !=0){
            int digit = num % 10; //get last digit
             reversed = reversed * 10+digit; //append digit
            num=num/10; // remove digit
        }

        if (original==reversed){
            System.out.println("Palindrome Number");
        }else {
            System.out.println("Not Palindrome");
        }
    }
}
