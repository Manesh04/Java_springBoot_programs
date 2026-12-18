package NewgenSoftware.stringPractice;

import java.util.Arrays;

public class AnagramCheck_4 {

    public static void main(String[] args) {

        String str1 = "silent";
        String str2 = "listen";

        char[] arr1 = str1.toLowerCase().toCharArray();
        char[] arr2 = str2.toLowerCase().toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if (Arrays.equals(arr1, arr2)){
            System.out.println("Is Anagram");
        }else {
            System.out.println("Not Anagram");
        }
    }
}
