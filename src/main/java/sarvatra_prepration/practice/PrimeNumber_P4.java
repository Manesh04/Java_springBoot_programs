package sarvatra_prepration.practice;

public class PrimeNumber_P4 {

    public static void main(String[] args) {

        for (int i = 0; i < 50; i++) {
            boolean isPrime = true;
            for (int j = 2; j < i / 2; j++) {
                if (i % j == 0){
                    isPrime = false;
                    break;
                }
            }

            if (isPrime){
                System.out.println("Is Prime Number: "+i);
            }else {
                System.out.println("Is Not Prime Number: "+i);
            }
        }

    }
}
