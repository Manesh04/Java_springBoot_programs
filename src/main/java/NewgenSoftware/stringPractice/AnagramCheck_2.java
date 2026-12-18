package NewgenSoftware.stringPractice;

import java.util.Arrays;

public class AnagramCheck_2 {

    public static void main(String[] args) {

        String str1 = "listen";
        String str2 = "Silent";

        char[] arr1 = str1.toLowerCase().toCharArray();
        char[] arr2 = str2.toLowerCase().toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if (Arrays.equals(arr1, arr2)){
            System.out.println("Angram");
        }else {
            System.out.println("Not Anagram");
        }
    }
}
