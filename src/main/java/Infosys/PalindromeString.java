package Infosys;

public class PalindromeString {

    public static void main(String[] args) {

//        String str = "madam";
//        String revers  = new StringBuilder(str).reverse().toString();
//
//        System.out.println(str.equals(revers));

//        PRACTICE

//        1.PR using StringBuilder

//        String str = "madam";
//
//        String rev = new StringBuilder(str).reverse().toString();
//
//        if (str.equals(rev)){
//            System.out.println(str+": Is Palindrome");
//        }else {
//            System.out.println(str+": Is not palindrome");
//        }

//        PR.2 Manual Approach

        String str = "racecarm";
        boolean isPalindrome = true;

        for (int i = 0; i < str.length()/2; i++) {
            if (str.charAt(i) != str.charAt(str.length()-1-i)){
                isPalindrome = false;
                break;
            }
        }

        System.out.println(isPalindrome ? "Palindrome" : "Not Palindrome");



//        WAP TO CHECK PALINDROME NUMBER

        int num = 1212121;
        int orignal = num;
        int rev  = 0;

        while (num > 0){
            int digit = num % 10; //get last digit
            rev = rev * 10 + digit; //built reversed number
            num = num /10; //remove last digit
        }

        if (orignal == rev){
            System.out.println(orignal+": Is Palindrome Number");
        }else {
            System.out.println(orignal+": Is Not Palindrome Number");
        }
    }
}
