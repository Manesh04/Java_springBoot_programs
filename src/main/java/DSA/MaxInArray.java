package DSA;

public class MaxInArray {

    public static void main(String[] args) {

        int[] arr = {3, 7, 4, 2, 9, 1, 12};

        int max = 0;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Maximum element is: " + max);
    }
}
