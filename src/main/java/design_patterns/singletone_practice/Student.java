package design_patterns.singletone_practice;

public class Student {

    private static Student student;

    private Student() {

    }

    public static Student getStudent() {
        if (student == null) {
            synchronized (Student.class) {
                if (student == null) {
                    student = new Student();
                }
            }
        }
        return student;
    }
}
