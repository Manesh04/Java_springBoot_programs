package com.example.annotations_practical.java8Features.defaultMethodsIn_Interface;

public interface A {

    default void sayHello(){
        System.out.println("A say hello");
    };
}

interface B{

    default void sayHello(){
        System.out.println("B say hello");
    }
}

class MyClass implements A,B{

    public static void main(String[] args) {

        MyClass myClass = new MyClass();
        myClass.sayHello();
    }

    @Override
    public void sayHello() {
        A.super.sayHello();
        System.out.println("My own Impl");
    }
}