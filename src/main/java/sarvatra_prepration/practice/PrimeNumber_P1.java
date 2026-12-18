package sarvatra_prepration.practice;

public class PrimeNumber_P1 {

    public static void main(String[] args) {

        int num = 1;
        boolean isPrime = true;

        if (num<=1){
            isPrime = false;

        }
        for (int i = 2; i < num; i++) {
            if (num % 2 ==0){
                isPrime = false;
                break;
            }
        }

        if (isPrime){
            System.out.println("Prime Number");
        }else {
            System.out.println("Not Prime");
        }
    }
}
