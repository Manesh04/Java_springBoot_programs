package design_patterns.factory_design_pattern;

public class DeveloperClient {

    public static void main(String[] args) {

//        Tight coupling

//        Employee employee = new AndroidDeveloper();
//        System.out.println(employee.salary());

        Employee employee1 = EmployeeFactory.getEmployee("ANDROID DEVELOPER");
        Employee employee2 = EmployeeFactory.getEmployee("WEB DEVELOPER");

        System.out.println(employee1.salary());
        System.out.println(employee2.salary());

    }
}
