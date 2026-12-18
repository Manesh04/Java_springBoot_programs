package Asked_Programes_In_Interview;

import java.util.Arrays;

public class ArrayRotation_v2 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int num = 2;

        leftRotate(arr, num);
        System.out.println(Arrays.toString(arr));
    }

    private static void leftRotate(int[] arr, int num) {
        reverse(arr, 0, num - 1);
        reverse(arr, num, arr.length - 1);
        reverse(arr, 0, arr.length - 1);
    }

    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
