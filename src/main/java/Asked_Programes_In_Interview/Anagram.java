package Asked_Programes_In_Interview;

import java.util.Arrays;

public class Anagram {

    public static void main(String[] args) {

        String str1 = "own";
        String str2 = "now";

        char [] char1 = str1.toCharArray();
        char [] char2 = str2.toCharArray();

        System.out.println("Char1: "+ Arrays.toString(char1));
        System.out.println("Char2: "+ Arrays.toString(char2));

        System.out.println("======================================");
        Arrays.sort(char1);
        Arrays.sort(char2);

        System.out.println("Char1: "+ Arrays.toString(char1));
        System.out.println("Char2: "+ Arrays.toString(char2));

        System.out.println(Arrays.equals(char1, char2));

    }
}
