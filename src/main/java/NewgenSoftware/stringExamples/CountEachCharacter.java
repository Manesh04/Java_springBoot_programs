package NewgenSoftware.stringExamples;

import java.util.HashMap;
import java.util.Map;

public class CountEachCharacter {

    public static void main(String[] args) {

        String str = "programming";

        Map<Character, Integer> freq = new HashMap<>();

        for (char ch: str.toCharArray()){
            freq.put(ch, freq.getOrDefault(ch, 0)+1);
        }

        for (Map.Entry<Character, Integer> entry: freq.entrySet()){
            System.out.println(entry.getKey()+" = "+entry.getValue());
        }
    }
}
