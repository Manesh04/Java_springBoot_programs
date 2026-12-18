package NewgenSoftware.stringExamples;

public class PalindromeString {

    public static void main(String[] args) {

//        String str = "madams";
//
//        String reverse = new StringBuilder(str).reverse().toString();
//
//        if (str.equals(reverse)){
//            System.out.println(str+" :Is Palindrome");
//        }else {
//            System.out.println(str+" :Not Palindrome");
//        }

        //Without using StringBuilder

        String str = "madam";
        boolean isPalindrome = true;

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }

        if (isPalindrome) {
            System.out.println(str + " : Is Palindrome");
        } else {
            System.out.println(str + " : Not Palindrome");
        }


    }
}
