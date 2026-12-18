package clover_infotech.asked_program;

import java.lang.reflect.Array;
import java.util.Arrays;

public class AnagramCheck_P1 {

    public static void main(String[] args) {

        String s1 = "manish";
        String s2  = "manisht";

        //Remove spaces and convert to lowercase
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

        if (Arrays.equals(a1, a2)){
            System.out.println("Anagram");
        }else {
            System.out.println("Not Anagram");
        }
    }
}
