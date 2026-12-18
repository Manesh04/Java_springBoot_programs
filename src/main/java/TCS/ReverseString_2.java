package TCS;

public class ReverseString_2 {

    public static void main(String[] args) {

        System.out.print(reverse("manish"));
    }

    public static String reverse(String string){

        char[] arr = string.toCharArray();
        int left = 0;
        int right = string.length()-1;

        while (left < right){
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }
}