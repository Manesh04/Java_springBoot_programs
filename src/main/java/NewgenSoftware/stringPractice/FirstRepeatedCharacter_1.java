package NewgenSoftware.stringPractice;

import java.util.HashSet;
import java.util.Set;

public class FirstRepeatedCharacter_1 {

    public static void main(String[] args) {

        String str = "programming";

        Set<Character> seen = new HashSet<>();

        for (char ch: str.toCharArray()){
            if (seen.contains(ch)){
                System.out.println("First Repeated character: "+ch);
                return;
            }
            seen.add(ch);
            System.out.println("seen :"+seen);
        }



        System.out.println("Not Found Repeated character");
    }
}
