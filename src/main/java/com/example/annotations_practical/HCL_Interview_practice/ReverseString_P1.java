package com.example.annotations_practical.HCL_Interview_practice;

import org.apache.logging.log4j.util.StringBuilders;

public class ReverseString_P1 {

    public static void main(String[] args) {

        String str = "LCH";
        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {

            rev = rev + str.charAt(i);
        }
        System.out.println("Reverse Sting: " + rev);


        // 2nd approach

        String reversed = new StringBuilder(str).reverse().toString();

        System.out.println("Reverse function: "+reversed);
    }
}
