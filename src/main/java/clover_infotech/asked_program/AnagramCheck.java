package clover_infotech.asked_program;

import java.util.Arrays;

public class AnagramCheck {

    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";

        //Remove spaces and covert to lowercase
        s1 = s1.replaceAll("\\s", "").toLowerCase();
        s2 = s2.replaceAll("\\s", "").toLowerCase();

        if(s1.length() != s2.length()){
            System.out.println("Not Anagram");
            return;
        }

        char [] a1 = s1.toCharArray();
        char [] a2 = s2.toCharArray();

        Arrays.sort(a1);
        Arrays.sort(a2);

        if(Arrays.equals(a1, a2)){
            System.out.println("Anagram");
        }else {
            System.out.println("Not Anagram");
        }
    }
}
