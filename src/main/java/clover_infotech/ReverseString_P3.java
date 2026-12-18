package clover_infotech;

public class ReverseString_P3 {

    public static void main(String[] args) {

        String str = "swarupa";
        String reverse = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse += str.charAt(i);
        }

        System.out.println("Reverse String : " + reverse);
    }
}
