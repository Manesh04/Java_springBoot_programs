package sarvatra_prepration.interviewAskedEx;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class BirthdayDaysInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter birth year: ");
        int year = sc.nextInt();

        System.out.println("Enter birth month: ");
        int month = sc.nextInt();

        System.out.println("Enter birth day: ");
        int day = sc.nextInt();

        LocalDate birthDate = LocalDate.of(year,month,day);
        LocalDate today = LocalDate.now();

        long days = ChronoUnit.DAYS.between(birthDate,today);

        System.out.println("Total days from birth till today: "+days);
    }
}
