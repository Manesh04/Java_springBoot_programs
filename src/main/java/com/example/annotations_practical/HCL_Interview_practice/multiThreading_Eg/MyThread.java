package com.example.annotations_practical.HCL_Interview_practice.multiThreading_Eg;

public class MyThread extends Thread{


    //Extending Thread class

    public void run(){
        System.out.println("Running application...");
    }
}

class test{

    public static void main(String[] args) {

        new MyThread().start();

    }
}
