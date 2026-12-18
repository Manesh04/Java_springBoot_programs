package Webdirekt;

import java.util.Arrays;

public class Anagram {

    public static void main(String[] args) {
        String s1 = "manish";
        String s2 = "shmanij";

        if (areAnagram(s1, s2) == true){
            System.out.println("true");
        }else {
            System.out.println("false");
        }
    }

    private static boolean areAnagram(String s1, String s2) {

        if (s1.length() != s2.length()){
            return false;
        }

        char[] s1Array = s1.toCharArray();
        char[] s2Array = s2.toCharArray();

        Arrays.sort(s1Array);
        Arrays.sort(s2Array);

        return Arrays.equals(s1Array, s2Array);
    }
}
