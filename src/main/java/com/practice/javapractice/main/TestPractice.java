package com.practice.javapractice.main;
/*
1..20
use two threads
1 thred-odd numbers
2 thread
o/p-th-1 --1
 */
public class TestPractice {

    public static void main(String[] args) {

        int n= 20;
        Runnable run1 = new Runnable() {
            @Override
            public synchronized  void run() {
                for(int i=1;i<=20;i++){

                        try{
                            if(i%2!=1){
                                System.out.println(Thread.currentThread().getName()+"="+i);
                                notifyAll();
                            }else{
                                wait();
                            }
                        }catch (Exception e){
                            e.printStackTrace();
                        }
                    }

                }

        };

        Runnable run2 = new Runnable() {
            @Override
            public synchronized void run() {
                for(int i=1;i<=20;i++){

                        try{
                            if(i%2==0){
                                System.out.println(Thread.currentThread().getName()+"="+i);
                                notify();
                            }else{
                                wait();
                            }
                        }catch (Exception e){
                            e.printStackTrace();
                        }
                    }
                }

        };


        Thread t1 = new Thread(run1);
        Thread t2 = new Thread(run2);


        t1.start();
        t2.start();
    }


}
