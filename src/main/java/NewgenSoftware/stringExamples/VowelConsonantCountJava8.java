package NewgenSoftware.stringExamples;

public class VowelConsonantCountJava8 {

    public static void main(String[] args) {

        String str = "programming".toLowerCase();

        long vowels = str.chars()
                .filter(ch -> "aeiou".indexOf(ch) != -1)
                .count();

        long consonants = str.chars()
                .filter(Character::isLetter)
                .filter(ch -> "aeiou".indexOf(ch) != -1)
                .count();

        System.out.println("Vowels: "+vowels);
        System.out.println("Consonants: "+consonants);
    }
}
