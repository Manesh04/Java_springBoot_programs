package Infosys;

public class ReverseString {

    public static void main(String[] args) {

//        String input = "fintech";

//        1st way
//        String rev = new StringBuilder(input).reverse().toString();
//        System.out.println(rev);

//        2nd way
//        String reverse = "";
//        for (int i = input.length()-1; i>=0; i--){
//            reverse += input.charAt(i);
//        }
//        System.out.println("Reverse String : "+reverse);

        //PRACTICE

//        1. Practice

        String input = "fintech";
//        String rev = new StringBuilder(input).reverse().toString();

        StringBuilder stringBuilder = new StringBuilder(input);
//        System.out.println("Reverse String : "+rev);

        String reverseStrBuilder = stringBuilder.reverse().toString();

        System.out.println(reverseStrBuilder);

        String reverse = "";
        for (int i = input.length()-1; i >=0 ; i--) {
            reverse += input.charAt(i);
        }

        System.out.println("Reverse logic: "+ reverse);

        System.out.println(reverseStrBuilder.equals(reverse));

    }
}
