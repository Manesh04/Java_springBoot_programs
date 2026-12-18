package clover_infotech;

public class ReverseString {

    public static void main(String[] args) {

        String str = "manish";
        String rev = "";
//        StringBuilder rev = new StringBuilder();

        for (int i= str.length()-1; i>=0; i--){
            //we can use append from StringBuffer for reverse string
//            rev.append(str.charAt(i));
            rev+= str.charAt(i);
        }

        System.out.println("Reverse String: "+rev);
    }
}
