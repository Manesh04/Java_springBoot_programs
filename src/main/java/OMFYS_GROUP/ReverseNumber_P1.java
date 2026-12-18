package OMFYS_GROUP;

public class ReverseNumber_P1 {

    public static void main(String[] args) {

        int num = 12345;
        int reverse = 0;

        while(num!= 0){

            int digit = num % 10; //get last digit
            reverse = reverse * 10 + digit; // append last digit
            num = num / 10; //remove digit
        }

        System.out.println("Reverse Number: "+ reverse);
    }
}
