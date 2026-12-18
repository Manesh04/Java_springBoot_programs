package NewgenSoftware.askedAndRandomExamples;

import java.util.LinkedHashMap;
import java.util.Map;

public class UniqueWord_V2 {

    public static void main(String[] args) {

        String str = "This is a test, this is a only test";

//        Remove all special characters
        String[] words = str.toLowerCase()
                .replaceAll("[^a-zA-Z\\s]", "")
                .split("\\s");

        Map<String, Integer> map = new LinkedHashMap<>();

//        Count the frequency of each word
        for (String word: words){
        map.put(word, map.getOrDefault(word, 0)+1);
        }

        // Print words that appear only once
        for (Map.Entry<String, Integer> entry: map.entrySet()){
            if (entry.getValue() == 1){
                System.out.println(entry.getKey());
            }
        }

    }
}
