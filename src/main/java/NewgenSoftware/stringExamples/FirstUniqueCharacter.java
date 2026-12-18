package NewgenSoftware.stringExamples;

import java.util.HashMap;
import java.util.Map;

public class FirstUniqueCharacter {

    public static void main(String[] args) {

        String str = "programming";
//        String str = "ppmmssggkkNN";

        Map<Character, Integer> freq = new HashMap<>();

        //Count frequency of each character
        for (char ch: str.toCharArray()){
            freq.put(ch, freq.getOrDefault(ch, 0)+1);
        }

        //Find first non-repeating character
        //String str = "programming";
        for (char ch: str.toCharArray()){
            if (freq.get(ch) == 1){
                System.out.println("First non-repeating: "+ch);
                return;
            }
        }

        System.out.println("No unique character found");
    }
}
