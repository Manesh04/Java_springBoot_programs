package com.example.annotations_practical.HCL_Interview_practice.multiThreading_Eg;

public class MyRunnable implements Runnable{
    @Override
    public void run() {
        System.out.println("Running Application");
    }

}


class RunnableTest{
    public static void main(String[] args) {

        Thread t = new Thread(new MyRunnable());
        t.start();

    }
}
