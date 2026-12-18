package design_patterns.factory_design_pattern;

public class AndroidDeveloper implements Employee{
    @Override
    public int salary() {
        System.out.println("Getting Android Developer Salary");
        return 50000;
    }
}
