package NewgenSoftware.stringPractice;

import java.util.HashMap;
import java.util.Map;

public class DuplicateCharacters_1 {
    public static void main(String[] args) {

        String str = "manish";
        boolean duplicateFound = false;
        Map<Character, Integer> freq = new HashMap<>();

        //count character frequency
        for (char ch: str.toCharArray()){
            freq.put(ch, freq.getOrDefault(ch, 0)+1);
        }

        for (Map.Entry<Character, Integer> entry: freq.entrySet()){
            if (entry.getValue() >= 2){
                System.out.println(entry.getKey()+" = "+entry.getValue());
                duplicateFound = true;
            }
        }

        if (!duplicateFound){
            System.out.println("No duplicate character found");
        }

    }
}
