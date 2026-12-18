package NewgenSoftware.stringPractice;

import java.util.LinkedHashMap;
import java.util.Map;

public class CountEachCharacter_2 {

    public static void main(String[] args) {

        String str = "programming";

        Map<Character, Integer> freq = new LinkedHashMap<>();

        //count frequency of each character
        for (char ch: str.toCharArray()){
            freq.put(ch, freq.getOrDefault(ch, 0)+1);
        }

      for (Map.Entry<Character, Integer> entry: freq.entrySet()){
          System.out.println(entry.getKey()+" = "+entry.getValue());
      }
    }
}
