package TCS;

public class ReverseString_1 {

    public static void main(String[] args) {

        String str = "manish";
        StringBuilder revers = new StringBuilder();

        for (int i = str.length()-1; i >=0 ; i--) {
            revers.append(str.charAt(i));
        }

        System.out.print(revers);
    }
}
