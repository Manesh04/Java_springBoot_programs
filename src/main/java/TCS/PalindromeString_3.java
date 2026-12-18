package TCS;

public class PalindromeString_3 {

    public static void main(String[] args) {

        System.out.println(isPalindrome("madam"));
    }

    public static boolean isPalindrome(String string){
        int left = 0;
        int right = string.length()-1;

        while (left< right){
            if (string.charAt(left) != string.charAt(right)){
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
