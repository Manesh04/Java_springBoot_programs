package design_patterns.singletone_practice;

public class main {

    public static void main(String[] args) {

        Student student1 = Student.getStudent();
        Student student2 = Student.getStudent();
        Student student3 = Student.getStudent();

        System.out.println(student1.hashCode());
        System.out.println(student2.hashCode());
        System.out.println(student3.hashCode());

        Employee employee1 = Employee.getEmployee();
        Employee employee2 = Employee.getEmployee();

        System.out.println("employee :"+employee1.hashCode());
        System.out.println("employee : "+employee2.hashCode());


    }
}
