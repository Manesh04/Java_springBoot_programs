package com.example.annotations_practical.HCL_Interview_practice;

public class ReverseNumber_P2 {

    public static void main(String[] args) {

        int num = 6789;
        int reverse = 0;

        while (num!=0){
            int digit = num%10; //get last digit
            reverse = reverse*10+digit; //Append digit
            num= num/10; //remove last digit
        }

        System.out.println("Reversed Numbers: "+reverse);
    }
}
