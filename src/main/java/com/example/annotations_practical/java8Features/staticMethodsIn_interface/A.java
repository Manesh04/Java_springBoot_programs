package com.example.annotations_practical.java8Features.staticMethodsIn_interface;

public interface A {

    static void sayHello(){
        System.out.println("hello");
    }

    default void sayBuy(){
        System.out.println("Buy");
    }
}

class MyClass implements A{

    public static void main(String[] args) {

        MyClass myClass = new MyClass();
        myClass.sayBuy();

//  If We need to call static methods in interface then we need to call method using class name.
        A.sayHello();
    }

}