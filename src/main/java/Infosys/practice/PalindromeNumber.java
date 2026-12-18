package Infosys.practice;

public class PalindromeNumber {

    public static void main(String[] args) {

        int number = 121212121;
        int original = number;
        int reverse = 0;

        while (number != 0){
            int digit = number % 10;
            reverse = reverse * 10 + digit;
            number = number /10;
        }

        System.out.println("Reverse: "+reverse);
        if (original == reverse){
            System.out.println(original +": Is Palindrome Number");
        }else{
            System.out.println(original +" : Is Not Palindrome Number");
        }
    }
}
