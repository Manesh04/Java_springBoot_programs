package Asked_Programes_In_Interview;

public class Compress {

    public static void main(String[] args) {

        String str = "AAABBBCCDDBBCCD";
        String result = compress(str);
        System.out.println(result);
    }

    public static String compress(String string){
        StringBuilder result = new StringBuilder();
        int count = 1;

        for (int i = 1; i < string.length(); i++) {
            if (string.charAt(i) == string.charAt(i-1)){
                count++;
            }else {
                result.append(string.charAt(i-1)).append(count);
                count = 1;
            }
        }
        result.append(string.charAt(string.length()-1)).append(count);
        return result.toString();
    }
}
