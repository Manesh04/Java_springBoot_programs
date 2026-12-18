package Coriolis_Technologies;

public class ReverseNumber {

    public static void main(String[] args) {

        int num = 112211;
        int orignal = num;
        int reverse = 0;

        while (num != 0){
            int digit = num % 10; //get last digit
            reverse = reverse * 10 + digit; //append last digit
            num = num / 10; //remove last digit;
        }

        System.out.println("Reverse Number: "+reverse);

        if (orignal == reverse){
            System.out.println("Palindrome");
        }else {
            System.out.println("Not Palindrome");
        }
    }
}
