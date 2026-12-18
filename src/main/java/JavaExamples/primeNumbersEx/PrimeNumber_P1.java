package JavaExamples.primeNumbersEx;

public class PrimeNumber_P1 {

    public static void main(String[] args) {

        int number = 11;
        boolean isPrime = true;
        for (int i = 2; i < number; i++) {
            if (number % i == 0){
                isPrime = false;
                break;
            }
        }
        if (isPrime){
            System.out.println("Prime Number");
        }else {
            System.out.println("Not prime");
        }
    }
}
