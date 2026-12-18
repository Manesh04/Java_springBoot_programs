package Webdirekt;

public class ReverseStringWithoutLoopAndFuntion {


    public static void main(String[] args) {

        String str = "java";
        String result = reverse(str);
        System.out.println(result);
    }

    public static String reverse(String str) {
        //Base condition
        if (str.isEmpty()) {
            return str;
        }

        return reverse(str.substring(1)) + str.charAt(0);
    }
}
