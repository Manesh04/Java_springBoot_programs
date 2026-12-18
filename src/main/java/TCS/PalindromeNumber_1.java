package TCS;

public class PalindromeNumber_1 {

    public static void main(String[] args) {

        int num = 112211;
        int original = num;
        int rev = 0;

        while (num != 0) {
            int digit = num % 10; //get last digit
            rev = rev * 10 + digit; //append last digit
            num = num /10; //remove last digit
        }

        if (original == rev){
            System.out.println("is palindrome");
        }else {
            System.out.println("not palindrome");
        }
    }
}
