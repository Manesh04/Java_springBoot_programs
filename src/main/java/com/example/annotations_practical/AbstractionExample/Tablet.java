package com.example.annotations_practical.AbstractionExample;

abstract public class Tablet {

    abstract void tablet();

    public void content(){
        System.out.println("Biotin");
    }
}

class Human extends Tablet{

    void tablet(){
        System.out.println("hair vitamin");
    }

}

class MainSecund{

    public static void main(String[] args) {

        Tablet tablet= new Human();

        tablet.tablet();
        tablet.content();
    }
}
