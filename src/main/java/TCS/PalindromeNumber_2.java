package TCS;

public class PalindromeNumber_2 {

    public static void main(String[] args) {

        int num = 112211;
        int original = num;
        int reverse = 0;

        while (num !=0){
            int digit = num % 10; //get last digit
            reverse = reverse * 10 +digit; //append last digit
            num = num / 10;
        }

        if (original == reverse){
            System.out.println("is palindrome");
        }else {
            System.out.println("not palindrome");
        }
    }
}
