package sarvatra_prepration.interviewAskedEx;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BirthdayDays {

    public static void main(String[] args) {


        //Calculate total days from Birthday till Today (Java 8)

        LocalDate birthDate = LocalDate.of(1998,9,5);

        LocalDate today = LocalDate.now();

        long days = ChronoUnit.DAYS.between(birthDate, today);

        System.out.println("Total days from birth till today: "+days);
    }
}
