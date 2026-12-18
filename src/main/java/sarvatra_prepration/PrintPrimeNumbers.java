package sarvatra_prepration;

public class PrintPrimeNumbers {

    public static void main(String[] args) {

        for (int i = 0; i < 100; i++) {
            boolean isPrime = true;
            for (int j = 2; j < i / 2; j++) {

                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime){
                System.out.println("Prime Numbers: "+i);
            }else {
                System.out.println("Not prime Number: "+i);
            }
        }
    }
}
