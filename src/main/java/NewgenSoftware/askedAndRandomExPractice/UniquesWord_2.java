package NewgenSoftware.askedAndRandomExPractice;

import java.util.LinkedHashMap;
import java.util.Map;

public class UniquesWord_2 {

    public static void main(String[] args) {

        String str = "This is a test, this is a only test";

        String[] words = str.toLowerCase()
                .replaceAll("[^a-zA-Z ]", "")
                .split(" ");

        Map<String, Integer> freq = new LinkedHashMap<>();

        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry: freq.entrySet()){
            if (entry.getValue() == 1){
                System.out.println("Unique word: "+entry.getKey()+" = "+entry.getValue());
            }
        }
    }
}
