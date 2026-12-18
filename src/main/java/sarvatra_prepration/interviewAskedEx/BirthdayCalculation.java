package sarvatra_prepration.interviewAskedEx;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class BirthdayCalculation {

    public static void main(String[] args) {

        LocalDate birthday = LocalDate.of(1998,9,5);
        LocalDate today = LocalDate.now();


        Period period = Period.between(birthday, today);

        long totalDays = ChronoUnit.DAYS.between(birthday, today);


        System.out.println("Age: "+period.getYears()+" years "+
                            period.getMonths()+" months "+
                period.getDays()+" Days ");

        System.out.println("Total Days Lived: "+totalDays);


    }
}
