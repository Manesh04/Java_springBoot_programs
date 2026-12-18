package OMFYS_GROUP;

public class PalindromeNumber_P1 {

    public static void main(String[] args) {

        int num = 112211;
        int orignal = num;
        int reverse = 0;

        while(num != 0){

            int digit = num % 10; //get last digit
            reverse = reverse * 10 + digit; // append last digit in reverse
            num = num / 10;
        }

        if (orignal == reverse){
            System.out.println("Palindrome Number");
        }else
            System.out.println("Not Palindrome");
    }
}
