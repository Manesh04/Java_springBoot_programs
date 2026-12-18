package NewgenSoftware.arrayPractice;

public class SecondHighest_2 {

    public static void main(String[] args) {

        int[] arr = {10, 5, 20, 8, 20, 15};

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int num: arr){
            if (num > highest){
                secondHighest = highest;
                highest = num;
            }

            if (num > secondHighest && num != highest){
                secondHighest = num;
            }
        }

        System.out.println("Second Highest Number: "+secondHighest);
    }
}
