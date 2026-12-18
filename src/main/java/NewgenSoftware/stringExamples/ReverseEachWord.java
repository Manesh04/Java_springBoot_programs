package NewgenSoftware.stringExamples;

public class ReverseEachWord {

    public static void main(String[] args) {

        String str = "Java is fun";

        String[] words = str.split(" ");
        StringBuilder result = new StringBuilder();

        for (String word: words){
            String reversedWord = new StringBuilder(word).reverse().toString();
            result.append(reversedWord).append(" ");
        }

        System.out.println(result.toString().trim());
    }
}
