package com.example.annotations_practical.java8Features.functionInterfaceExp;

@FunctionalInterface
public interface FunctionalInterfaceEx {

//    Functional interface allow only one abstract method.
//    We cant make multiple abstract methods in functional interface.
//    We can have number of default and static methods in functional interface.

    public void sayHello();

     default void sayBuy(){
     };

     public static void sayOk(){

     }
}
