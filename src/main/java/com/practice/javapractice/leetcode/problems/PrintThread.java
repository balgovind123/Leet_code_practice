package com.practice.javapractice.leetcode.problems;

public class PrintThread {
    public static void main(String[] args) {
        Thread t1 = new Thread(new printTask(0));
        Thread t2 = new Thread(new printTask(1));

        t1.start();
        t2.start();
    }
}

class printTask implements Runnable {

    final static Object lock = new Object();
     int threadId;
     static int count = 1;

    public printTask(int threadId) {
        this.threadId = threadId;
    }

    @Override
    public void run() {

        while (count <= 20) {
            synchronized (lock) {
                if (count % 2 == threadId) {
                    System.out.println(count);
                    count++;
                    lock.notify();
                } else {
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
