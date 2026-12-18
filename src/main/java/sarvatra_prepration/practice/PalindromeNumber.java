package sarvatra_prepration.practice;

public class PalindromeNumber {
    public static void main(String[] args) {

        int num = 112211;
        int orignal = num;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10; //get last digit
            reversed = reversed * 10 + digit; // append digit
            num = num / 10; //remove digit
        }

        if (orignal == reversed){
            System.out.println("Number is Palindrome");
        }else {
            System.out.println("Number is Not Palindrome");
        }
    }
}
