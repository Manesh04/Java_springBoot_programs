package NewgenSoftware.stringPractice;

import java.util.LinkedHashMap;
import java.util.Map;

public class DuplicateCharacters_3 {

    public static void main(String[] args) {

        String str = "programming";

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() >= 2){
                System.out.println("Duplicate characters: "+entry.getKey());
            }
        }
    }
}
