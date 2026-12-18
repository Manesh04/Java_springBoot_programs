package Asked_Programes_In_Interview;

import java.util.Arrays;

public class ArrayRotation_self {

    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,6,7};
        int num = 2;

        leftRotation(arr, num);
        rightRotation(arr, num);
    }

    private static void rightRotation(int[] arr, int num) {
        for (int i = 0; i < num; i++) {
            //7,6,1,2,3,4,5
            int temp = arr[arr.length-1];
            for (int j = arr.length-1; j > 0; j--) {
                arr[j] = arr[j-1];
            }
            arr[0] = temp;
        }

        System.out.println("Inside the Array after Right Rotation "+num+" Position");
        System.out.println(Arrays.toString(arr));
    }

    private static void leftRotation(int[] arr, int num) {
        for (int i = 0; i < num; i++) {
            //3,4,5,6,7,1,2
            int temp = arr[0];
            for (int j = 0; j < arr.length-1; j++) {
                arr[j] = arr[j+1];
            }

            arr[arr.length-1] = temp;
        }

        System.out.println("Inside the Array after left Rotation "+num+" Position");
        System.out.println(Arrays.toString(arr));
    }
}
