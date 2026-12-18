package OMFYS_GROUP;

public class PalindromeNumber {

    public static void main(String[] args) {

        int num = 125521;
        int orignal = num;
        int reverse = 0;

        while (num != 0) {
            int digit = num % 10; //get last digit
            reverse = reverse * 10 + digit; //append last digit
            num = num / 10; //remove last digit
        }

        if (orignal == reverse) {
            System.out.println("Number is Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }


    }
}
