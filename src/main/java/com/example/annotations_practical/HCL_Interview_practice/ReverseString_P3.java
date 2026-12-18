package com.example.annotations_practical.HCL_Interview_practice;

public class ReverseString_P3 {

    public static void main(String[] args) {

        String str = "Manish";
        String reversed = "";

        for (int i = str.length()-1; i >= 0 ; i--) {
            reversed+= str.charAt(i);
        }

        System.out.println("Original String: "+ str);
        System.out.println("Reversed String: "+reversed);
    }
}
