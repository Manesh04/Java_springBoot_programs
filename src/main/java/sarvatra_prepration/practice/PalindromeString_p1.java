package sarvatra_prepration.practice;

public class PalindromeString_p1 {

    public static void main(String[] args) {

        String str = "madam";

        int start = 0;
        int end = str.length() - 1;
        boolean isPalindrome = true;

        while (start < end) {
            if (str.charAt(start)!=str.charAt(end)){
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        System.out.println("Is Palindrome: "+isPalindrome);
    }
}
