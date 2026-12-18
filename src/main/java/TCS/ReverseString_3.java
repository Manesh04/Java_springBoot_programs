package TCS;

public class ReverseString_3 {

    public static void main(String[] args) {

        String str = "manish";
        StringBuilder reverse = new StringBuilder();

        for (int i = str.length()-1; i >= 0 ; i--) {
            reverse.append(str.charAt(i));
        }

        System.out.print("Reverse String: "+reverse);
    }
}
