package NewgenSoftware.stringExamples;

public class LongestSubstringV2 {
    public static void main(String[] args) {

//        String str = "programming";
        String str = "abcabcbb";
         String longest = "";

        for (int i = 0; i < str.length(); i++) {
            String current = "";

            for (int j = i; j < str.length(); j++) {
                char ch = str.charAt(j);

                if (current.indexOf(ch) != -1){
                    break; //repeated character found
                }

                current += ch;

                if (current.length() > longest.length()){
                    longest =current;
                }
            }
        }

        System.out.println("Longest Substring: "+longest);
        System.out.println("Length: "+longest.length());
    }
}
