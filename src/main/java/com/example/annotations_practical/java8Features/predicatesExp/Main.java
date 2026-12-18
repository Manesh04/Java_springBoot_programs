package com.example.annotations_practical.java8Features.predicatesExp;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

//        example 1
        Predicate<Integer> salaryGraterThanOneLac = X -> X > 100000;
        System.out.println(salaryGraterThanOneLac.test(1000000));

//      Example 2
        Predicate<Integer> isEven = X -> X % 2 == 0;
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        for (Integer i : numbers) {
            if (isEven.test(i)) {
                System.out.println(i);
            }
        }

        Predicate<String> startWithLatterV = X -> X.toLowerCase().charAt(0) == 'm';
//         System.out.println("String Predicate:: "+startWithLatterV.test("Manish"));


        Predicate<String> endsWithLatterH = X -> X.toLowerCase().charAt(X.length() - 1) == 'h';
//        System.out.println("Ends with :: "+endsWithLatterH.test("vaibhav"));

        Predicate<String> and = startWithLatterV.and(endsWithLatterH);
        Predicate<String> or = startWithLatterV.or(endsWithLatterH);
        System.out.println("AND method:: " + and.test("Manish"));
        System.out.println("OR method:: " + or.test("Manish"));
        System.out.println("Negate method:: " + startWithLatterV.negate().test("Manish"));


        List<Integer> addOfNumbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        int sum = numbers.stream().filter(n -> n % 2 == 0).mapToInt(n -> n).sum();
        System.out.println("SUM:: " + sum);

        Student s1 = new Student("Ram", 1);
        Student s2 = new Student("Sham", 2);

        Predicate<Student> studentPredicate = X -> X.id > 1;

        System.out.println("Student Predicate:: " + studentPredicate.test(s2));

//        isEqual method

        Predicate<Object> predicate = Predicate.isEqual("Manish");
        System.out.println("isEqual Method:: " + predicate.test("Manish"));


        Predicate<Integer> predicate1 = x -> x % 2 == 0;
        Function<Integer, Integer> function = x -> x * x;
        Consumer<Integer> consumer = x -> System.out.println(x);
        Supplier<Integer> supplier = () -> 100;

        if (predicate1.test(supplier.get())) {
            consumer.accept(function.apply(supplier.get()));
        }


        Function<Integer, Integer> function1 = x -> x * x;
        Function<String, String> stringStringFunction = str -> str.toLowerCase();
        Function<String, Integer> stringFunction = str -> str.length();

        System.out.println("BINARY OPERATOR:: " + function1.apply(5));
        System.out.println("string lOWER OPERATOR:: " + stringStringFunction.apply("MANISH"));
        System.out.println("string length OPERATOR:: " + stringFunction.apply("MANISH"));


        UnaryOperator<Integer> unaryOperator = x -> x * x;
        UnaryOperator<String> unaryString = str -> str + str;
        System.out.println("UNARY OPERATOR:: " + unaryOperator.apply(2));

        BiFunction<String, String, String> biFunction = (str1, str2) -> str1 + str2;
        System.out.println("Bi function:: "+biFunction.apply("Hello","World"));

//        constructor reference



        List<String> names = Arrays.asList("Manish","Vaibhav","Akshay");
        names.forEach(x-> System.out.println(x));
        names.forEach(Main::somethingPrint);

        List<Friends> friendsList = names.stream().map(Friends::new).collect(Collectors.toList());
        System.out.println("Friends List::"+ friendsList );
    }
    public static void somethingPrint(String s){
        System.out.println("Method reference:: "+s);
    }

    public static class Student {

        public String name;
        public int id;

        public Student(String name, int id) {
            this.name = name;
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        @Override
        public String toString() {
            return "Student{" +
                    "name='" + name + '\'' +
                    ", id=" + id +
                    '}';
        }
    }



}

