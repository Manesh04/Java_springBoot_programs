package sarvatra_prepration.interviewAskedEx;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class BirthdayPeriod_P2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Year: ");
        int year = sc.nextInt();

        System.out.println("Enter Month: ");
        int month = sc.nextInt();

        System.out.println("Enter date: ");
        int date = sc.nextInt();


        LocalDate birthday = LocalDate.of(year, month, date);
        LocalDate today = LocalDate.now();

        Period period = Period.between(birthday, today);

        System.out.println("Year: "+period.getYears());
        System.out.println("Month: "+period.getMonths());
        System.out.println("Days: "+period.getMonths());
    }
}
