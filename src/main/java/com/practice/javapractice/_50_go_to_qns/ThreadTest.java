package com.practice.javapractice._50_go_to_qns;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadTest {
    public static void main(String[] args) {
//        ExecutorService exec = Executors.newFixedThreadPool(2);
//        AtomicInteger count = new AtomicInteger();
//        exec.submit(
//                ()->{
//                    for(int i=0;i<20;i++){
//                        System.out.println(count.getAndIncrement());
//                    }
//
//                }
//        );

        Thread t1 = new Thread(new printtest(0));
        Thread t2 = new Thread(new printtest(1));
        t1.start();
        t2.start();

    }
}

class printtest implements Runnable{
    private int threadId;
    static int count=0;
    final static Object lock = new Object();

    public printtest(int threadId) {
        this.threadId = threadId;
    }

    @Override
    public void run() {
        while(count<20){
            synchronized (lock){
                if(count%2==threadId){
                    System.out.println(count++);
                    lock.notify();
                }else{
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }

    }
}
