package com.practice.javapractice.main;

public class PrintEvenOdd {

    static int n;
    int counter=1;
    void print_odd() throws InterruptedException {
        synchronized (this){
        while(counter<=n){

                if(n%2==1){
                    wait();
                }

                    System.out.println(counter);
            counter++;
            }

            notify();
        }
    }

     void print_even() throws InterruptedException {
         synchronized (this){
         while(counter<=n){
                 if (n % 2 == 0) {
                     wait();
                 }
             System.out.println(counter);
             counter++;
         }

             notify();

         }
    }
    public static void main(String[] args) {
        n=10;
        PrintEvenOdd printEvenOdd = new PrintEvenOdd();
        Thread t1 = new Thread() {
            @Override
            public void run() {
                try {
                    printEvenOdd.print_odd();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Thread t2 = new Thread() {
            @Override
            public void run() {
                try {
                    printEvenOdd. print_even();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        t1.start();
    t2.start();

    }
}
