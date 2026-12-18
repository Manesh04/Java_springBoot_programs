package OMFYS_GROUP;

public class SecondHighestNumber {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 3, 8, 10, 2, 1};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }
        System.out.println("Secund Highest: " + second);
    }
}
