package NewgenSoftware.arrayPractice;

public class MissingNumbers_1 {

    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 6, 7, 9};

        int max = arr[arr.length - 1];

        for (int i = 1; i <= max; i++) {
            boolean found = false;

            for (int num : arr) {
                if (num == i) {
                    found = true;
                    break;
                }
            }

            if (!found){
                System.out.print(i+" ");
            }
        }
    }
}
