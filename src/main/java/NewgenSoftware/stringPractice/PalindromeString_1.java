package NewgenSoftware.stringPractice;

public class PalindromeString_1 {
    public static void main(String[] args) {

        String str = "madams";

        boolean isPalindrome = true;
        int left = 0;
        int right = str.length()-1;

        while (left < right){
            if (str.charAt(left) != str.charAt(right)){
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }

        if (isPalindrome){
            System.out.println("Palindrome");
        }else {
            System.out.println("Not");
        }
    }
}
