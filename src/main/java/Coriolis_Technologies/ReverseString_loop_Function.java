package Coriolis_Technologies;

public class ReverseString_loop_Function {

    public static void main(String[] args) {

        String str = "java";
        String reverse = "";

        for (int i = str.length()-1; i >=0 ; i--) {

            reverse += str.charAt(i);
        }

        System.out.println("Reverse String: "+reverse);
    }

}
