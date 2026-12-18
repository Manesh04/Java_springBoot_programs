package sarvatra_prepration;

public class ReverseString {

    public static void main(String[] args) {

        System.out.println("Approach 1: Using for loop");

        String str = "manish";
        String rev = "";


//        for (int i = str.length() - 1; i >= 0; i--) {
//            rev += str.charAt(i);
//        }
//        System.out.print("Reverse String: " + rev);



        System.out.println("Approach 2: Using StringBuilder");

        StringBuilder builder = new StringBuilder(str);
        System.out.print("StringBuilder reverse: "+builder.reverse().toString());



    }
}
