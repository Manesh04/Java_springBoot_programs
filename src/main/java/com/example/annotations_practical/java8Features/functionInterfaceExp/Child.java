package com.example.annotations_practical.java8Features.functionInterfaceExp;

@FunctionalInterface
public interface Child extends FunctionalInterfaceEx {

//    Example 1
//    If we can inherit same method from paren class then it will be fine
     void sayHello();

//    Example 2
/*    If you have Crate another method in this interface then it will be not
      Functional Interface */

//     void sayBuy();

//   Example 3
    /* Also we can make number of default & static methods it wil be fine for Functional
     Interface */
     default void sayMorning(){
    }

    static void sayGoodNight(){

    }

}
