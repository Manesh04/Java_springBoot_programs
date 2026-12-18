package sarvatra_prepration.interviewAskedEx;

import java.time.LocalDate;
import java.time.Period;

public class BirthdayPeriod_P1 {

    public static void main(String[] args) {

        LocalDate birthday = LocalDate.of(1998,9,5);

        LocalDate today = LocalDate.now();

        Period period = Period.between(birthday,today);

        System.out.println("Year: "+period.getYears());
        System.out.println("Month: "+period.getMonths());
        System.out.println("Days: "+period.getDays());
    }
}
