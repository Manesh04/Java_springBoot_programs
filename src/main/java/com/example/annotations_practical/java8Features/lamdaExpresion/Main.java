package com.example.annotations_practical.java8Features.lamdaExpresion;

public class Main {

    public static void main(String[] args) {
//        Employee employee = new SoftwareEngineer();
//        System.out.println(employee.getName());


//        Using Lambda Expression
        Employee employee = () -> "Software Engineer";
        System.out.println(employee.getName());

        Employee editor = ()->"Editor";
        System.out.println(editor.getName());
    }


    /*Interface reference can be used to hold lambda expression.
    * Using lambda expression we don't need to use any separate implementation class
    * */
}
