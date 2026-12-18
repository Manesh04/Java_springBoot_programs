package com.example.annotations_practical.HCL_Interview_practice;

public class ReverseString_P4 {

    public static void main(String[] args) {

        String str = "manish";
        String reversed = "";

        for (int i = str.length()-1; i >=0 ; i--) {

            reversed += str.charAt(i);
        }

        System.out.print("Reversed: "+reversed);
    }
}
