package sarvatra_prepration.interviewAskedEx;

import java.time.LocalDate;
import java.time.Period;

public class BirthdayPeriod {

    public static void main(String[] args) {

        LocalDate birthdate = LocalDate.of(1998, 9,5);
        LocalDate today = LocalDate.now();

        Period period = Period.between(birthdate, today);

        System.out.println("Years: "+period.getYears());
        System.out.println("Months: "+period.getMonths());
        System.out.println("Days: "+period.getDays());
    }
}
