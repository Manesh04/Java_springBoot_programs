package NewgenSoftware.stringPractice;

import java.util.HashMap;
import java.util.Map;

public class FirstUniqueCharacter_1 {

    public static void main(String[] args) {

//        String str = "programming";
        String str = "mmnnoopp";

        Map<Character, Integer> freq = new HashMap<>();

        for (char ch: str.toCharArray()){
            freq.put(ch, freq.getOrDefault(ch, 0)+1);
        }

        for (char ch: str.toCharArray()){
            if (freq.get(ch) == 1){
                System.out.println("First unique character: "+ch);
                return;
            }
        }
        System.out.println("Not found unique character");
    }
}
