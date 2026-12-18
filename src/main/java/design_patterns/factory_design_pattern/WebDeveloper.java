package design_patterns.factory_design_pattern;

public class WebDeveloper implements Employee{
    @Override
    public int salary() {
        System.out.println("Getting Web Developer Salary");
        return 40000;
    }
}
