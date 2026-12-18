package NewgenSoftware.askedAndRandomExPractice;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class TotalDaysFromBirthday_1 {

    public static void main(String[] args) {

        LocalDate birthday = LocalDate.of(1998, 9, 5);

        LocalDate today = LocalDate.now();

        Period period = Period.between(birthday, today);

        System.out.println("Years: "+period.getYears());
        System.out.println("Months: "+period.getMonths());
        System.out.println("Days: "+period.getDays());

        long totalDays = ChronoUnit.DAYS.between(birthday, today);

        System.out.println("Total days: "+ totalDays);
    }
}
