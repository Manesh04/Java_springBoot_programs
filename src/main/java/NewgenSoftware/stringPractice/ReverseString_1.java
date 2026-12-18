package NewgenSoftware.stringPractice;

public class ReverseString_1 {

    public static void main(String[] args) {

        String str = "manish";

        StringBuilder revrse = new StringBuilder();

        for (int i = str.length()-1; i >=0 ; i--) {
            revrse.append(str.charAt(i));
        }

        System.out.println("Reverse String: "+revrse);

    }


}
