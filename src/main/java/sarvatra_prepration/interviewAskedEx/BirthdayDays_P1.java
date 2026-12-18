package sarvatra_prepration.interviewAskedEx;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BirthdayDays_P1 {
    public static void main(String[] args) {

        LocalDate birthDay = LocalDate.of(1998,9,5);

        LocalDate today = LocalDate.now();

        long totalDays = ChronoUnit.DAYS.between(birthDay, today);

        System.out.println("Total days: "+totalDays);
    }
}
