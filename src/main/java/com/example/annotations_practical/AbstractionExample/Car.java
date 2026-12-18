package com.example.annotations_practical.AbstractionExample;

abstract public class Car {

    abstract void drive();

    public void start(){
        System.out.println("Car starting...");
    }
}

class Tesla extends Car{

    void drive(){
        System.out.println("Tesla is driving...");
    }
}

class Main{

    public static void main(String[] args) {

        Car myCar = new Tesla();
        myCar.start();
        myCar.drive();
    }
}
