package NewgenSoftware.stringPractice;

import java.util.LinkedHashMap;
import java.util.Map;

public class CountEachCharacter_1 {

    public static void main(String[] args) {

        String str = "programming";

        Map<Character, Integer> map = new LinkedHashMap<>();

        //count frequency of each character
        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }


    }
}
