package TCS;

public class SecondLargest_1 {

    public static void main(String[] args) {

        int[] arr = {1, 10, 2, 3, 4, 15, 5, 6};
        System.out.println("Secund Largest: " + secundLargest(arr));
    }

    public static int secundLargest(int[] arr) {
        int first = Integer.MIN_VALUE;
        int secund = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first){
                secund = first;
                first = num;
            } else if (num > secund && num !=first) {
                secund = first;
            }

        }
        return secund;
    }
}
