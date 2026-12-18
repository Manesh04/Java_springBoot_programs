package sarvatra_prepration.interviewAskedEx;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class BirthdayDaysInput_P1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter birth year: ");
        int year = sc.nextInt();

        System.out.println("Enter month: ");
        int month = sc.nextInt();

        System.out.println("Enter birth date: ");
        int day = sc.nextInt();

        LocalDate today = LocalDate.now();
        LocalDate birthday = LocalDate.of(year, month, day);

        long totalDays = ChronoUnit.DAYS.between(birthday,today);

        System.out.println("Total days: "+totalDays);
    }
}
