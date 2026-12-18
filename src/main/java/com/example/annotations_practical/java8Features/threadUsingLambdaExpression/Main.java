package com.example.annotations_practical.java8Features.threadUsingLambdaExpression;

public class Main {

    public static void main(String[] args) {

//        Implemented class
//        MyClass myClass = new MyClass();
//        Thread childThread = new Thread(myClass);
//        childThread.run();

//        Without implementing class access functional interface method implementation
        Runnable runnable = () -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Buy " + i);
            }
        };

        Thread childThread = new Thread(runnable);
        childThread.run();
    }
}
