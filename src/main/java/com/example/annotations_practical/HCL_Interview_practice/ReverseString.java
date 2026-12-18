package com.example.annotations_practical.HCL_Interview_practice;

public class ReverseString {

    public static void main(String[] args) {

        String str = "MANISH";
        String rev = "";

        for (int i = str.length()-1; i >= 0 ; i--) {

            rev+= str.charAt(i);
        }

        System.out.println("Reverse String: "+rev);
    }
}
