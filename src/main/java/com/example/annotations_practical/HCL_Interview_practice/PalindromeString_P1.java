package com.example.annotations_practical.HCL_Interview_practice;

public class PalindromeString_P1 {

//    String: "madam", "racecar", "level"
//    Number: 121, 1331, 12321

    public static void main(String[] args) {

        String str = "racecar";
        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        if (str.equals(reversed)) {
            System.out.println(str + " : is a palindrome");
        }else {
            System.out.println(str+" : is a not palindrome");
        }
    }
}
