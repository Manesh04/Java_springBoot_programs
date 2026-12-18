package JavaExamples.primeNumbersEx;

public class AllPrimeNumbers {

    public static void main(String[] args) {

        for (int i = 2; i <= 100; i++) {
            boolean isPrime = true;

            for (int j = 2; j < i / 2; j++) {

                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println("Prime Number: " + i);
            } else {
                System.out.println("Not Prime: " + i);
            }
        }
    }
}
