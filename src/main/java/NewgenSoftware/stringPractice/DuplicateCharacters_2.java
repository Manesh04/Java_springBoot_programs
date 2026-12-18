package NewgenSoftware.stringPractice;

import java.util.LinkedHashMap;
import java.util.Map;

public class DuplicateCharacters_2 {

    public static void main(String[] args) {

        String str = "programmming";

        Map<Character, Integer> freq = new LinkedHashMap<>();

        for (char ch: str.toCharArray()){
            freq.put(ch, freq.getOrDefault(ch, 0)+1);
        }

        for (Map.Entry<Character, Integer> entry: freq.entrySet()){
            if (entry.getValue() >= 2){
                System.out.println("Duplicate : "+entry.getKey()+" = "+entry.getValue());
            }
        }
    }
}
