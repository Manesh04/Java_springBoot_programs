package DSA.practice;

public class MaxInArray_P1 {

    public static void main(String[] args) {

        int[] arr = {5, 4, 3, 7, 8, 4, 9, 5};

        int max = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Maximum element is: "+max);
    }
}
