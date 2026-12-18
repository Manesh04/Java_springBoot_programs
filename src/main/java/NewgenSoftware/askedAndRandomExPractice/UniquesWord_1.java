package NewgenSoftware.askedAndRandomExPractice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class UniquesWord_1 {

    public static void main(String[] args) {

        String str = "This is a test, this is a only test.";

        String[] words = str.toLowerCase()
                .replaceAll("[^a-zA-Z ]", "")
                .split(" ");

        boolean isUniqueWord = false;

        //map did not maintain insertion order
//        Map<String, Integer> map = new HashMap<>();

        //LinkedHashMap maintain insertion order
        Map<String, Integer> map = new LinkedHashMap<>();

        //Count word frequency
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        //Found unique word
        for (String word: words){
            if (map.get(word) == 1){
                System.out.println("Unique Word: "+word);
                isUniqueWord = true;
            }
        }
        for (Map.Entry<String, Integer> entry: map.entrySet()){
            System.out.println(entry.getKey()+" = "+entry.getValue());
        }

        if (!isUniqueWord){
            System.out.println("Not Unique Word");
        }
    }
}
