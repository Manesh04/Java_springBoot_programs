package com.example.annotations_practical.HCL_Interview_practice;

public class PalindromeString_P3 {

    public static void main(String[] args) {

        String str = "racecar";
        String reversed = "";

        for (int i = str.length()-1; i >=0 ; i--) {
            reversed += str.charAt(i);
        }

        if (str.equals(reversed)){
            System.out.println("Palindrome String");
        }else {
            System.out.println("Not Palindrome String");
        }
    }
}
