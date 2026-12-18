package clover_infotech;

public class ReverseString_P1 {

    public static void main(String[] args) {

        String str = "fintech";
        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }

        System.out.println("Reverse String: " + rev);
    }
}
