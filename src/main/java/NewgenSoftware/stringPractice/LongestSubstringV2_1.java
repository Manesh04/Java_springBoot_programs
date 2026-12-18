package NewgenSoftware.stringPractice;

public class LongestSubstringV2_1 {

    public static void main(String[] args) {

        String str = "abcabcbb";

        String longest = "";

        for (int i = 0; i < str.length(); i++) {
            String current = "";
            for (int j = i; j < str.length(); j++) {
                char ch = str.charAt(j);
                if (current.indexOf(ch) != -1){
                    break; //find duplicate character
                }

                current += ch;

                if (current.length() > longest.length()){
                    longest = current;
                }
            }
        }

        System.out.println("Longest Substring: "+longest);
        System.out.println("Length: "+longest.length());
    }
}
