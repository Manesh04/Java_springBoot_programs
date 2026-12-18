package com.example.annotations_practical.HCL_Interview_practice;

public class PalindromeStringEfficient {

    /*
    * Approach 2: Using Two Pointers (More Efficient)
    * */


    public static void main(String[] args) {

        String str = "racecarr";
        boolean isPalindrome = true;
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {

            if (str.charAt(left) != str.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        if (isPalindrome) {
            System.out.println("Palindrome String");
        } else {
            System.out.println("Not Palindrome String");
        }

    }
}
