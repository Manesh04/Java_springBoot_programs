package sarvatra_prepration.practice;

public class PalindromeNumber_P1 {

    public static void main(String[] args) {

        int num = 112211;
        int orignial = num;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num = num / 10;
        }

        if (orignial == reversed){
            System.out.println("Number is Palindrome");
        }else {
            System.out.println("Number is not palindrome");
        }
    }
}
