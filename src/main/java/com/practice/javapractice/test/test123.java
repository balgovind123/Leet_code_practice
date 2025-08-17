package com.practice.javapractice.test;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3.
 */

public class test123 {
    public static void main(String[] args) {
        Thread p1 = new Thread(new PrintTask1(0));
        Thread p2 = new Thread(new PrintTask1(1));
        p1.start();
        p2.start();


//        ExecutorService ex = Executors.newFixedThreadPool(2);
//        for(int i=0;i<20;i++){
//            int finalI = i;
//            ex.execute(()-> System.out.println(finalI));
//        }
//ex.shutdown();
//    }

    }
}
class PrintTask1 implements Runnable{

    static int count=0;
    int threadId;
    final static Object lock = new Object();
    public PrintTask1(int i) {
        this.threadId = i;
    }

    @Override
    public void run() {
      while (count<20){
        synchronized (lock){
            if(count%2==threadId){
                System.out.println(count+"=="+Thread.currentThread());
                count++;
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