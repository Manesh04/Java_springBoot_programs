package Infosys.practice;

public class ReverseString {

    public static void main(String[] args) {

        String str = "infosys";
        String reverse = "";
        //using stringBuilder method
        String rev = new StringBuilder(str).reverse().toString();
        System.out.println("Reverse String: " + rev);

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse += str.charAt(i);
        }

        System.out.println("Reverse with loop: " + reverse);
    }
}
