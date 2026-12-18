package com.example.annotations_practical.java8Features.lambdaWithAnonymousInnerClass;

public class Main {

    public static void main(String[] args) {

//        Employee employee = new SoftwareEngineer();
//        System.out.println(employee.salary());

/*        We can't make interface object and if we have made interface object then we
        need to implement methods for this interface
        and it is called as anonymous inner class */

        Employee employee = new Employee() {
            @Override
            public String salary() {
                return "100";
            }

        };
        System.out.println(employee.salary());
    }
}
