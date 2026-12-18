package NewgenSoftware.askedAndRandomExamples;

import java.util.HashMap;
import java.util.Map;

/* QUESTION : find the word that appears only once in the given sentence
    Input: This is a test, this is a only test
    Expected Output: only
* */
public class UniqueWord {

    public static void main(String[] args) {

        String str = "This is a test, this is a only test.";

        // Remove special characters and convert to lowercase
//        str = str.replaceAll("[^a-zA-Z ]", "").toLowerCase();
//        String[] words = str.split(" ");

//        String[] words = str.toLowerCase()
//                .replaceAll("[^a-zA-Z\\s]", "")
//                .split("\\s+");

        String[] words = str.toLowerCase()
                .replaceAll("[^a-zA-Z ]", "")
                .split(" ");

        Map<String, Integer> map = new HashMap<>();

//        Count word frequency
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

//        Find word that appears only once
        for (String word : words) {
            if (map.get(word) == 1) {
                System.out.println(word);
            }
        }
    }
}
