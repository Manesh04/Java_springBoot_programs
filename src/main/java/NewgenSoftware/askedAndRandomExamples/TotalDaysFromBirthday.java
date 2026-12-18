package NewgenSoftware.askedAndRandomExamples;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class TotalDaysFromBirthday {

    public static void main(String[] args) {

        LocalDate birthdate = LocalDate.of(1998,9,5);
        LocalDate today = LocalDate.now();

        Period age = Period.between(birthdate, today);

        System.out.println("Years: "+age.getYears());
        System.out.println("Months: "+age.getMonths());
        System.out.println("Days: "+age.getDays());

        long days = ChronoUnit.DAYS.between(birthdate, today);

        System.out.println("Total Days From Birth till Date: "+days);
    }
}
