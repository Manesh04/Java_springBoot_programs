package com.example.annotations_practical.HCL_Interview_practice;

public class ReverseString_P2 {

    public static void main(String[] args) {

        String str = "HCL";
        String reverse = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse += str.charAt(i);
        }
        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reverse);



        //Pre defined method using reverse string StringBuilder

        String stringBuilder = new StringBuilder(str).reverse().toString();
        System.out.println("STRING BUILDER REVERSE: "+stringBuilder);
    }
}
