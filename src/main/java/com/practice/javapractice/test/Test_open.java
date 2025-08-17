package com.practice.javapractice.test;


import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

/*
(1-100)
Thread1-Even-
Thread2--odd
 */
public class Test_open {
    public static void main(String[] args) {


        int sum = Stream.iterate(new int[]{0,1}, x->new int[]{x[1],x[0]+x[1]})
                .limit(8)
                .map(x->x[0])
                .collect(toList())
                .stream()
                .distinct()
                .filter(i->i%2==0)
                .mapToInt(i->i)
                .sum();
        System.out.println(sum);


//        ExecutorService executor = Executors.newFixedThreadPool(2);
//    for(int i=0;i<20;i++){
//        int n=i;
//        executor.submit(()->{
//            System.out.println(n);
//        });
//    }
//
//        executor.shutdown();


//        List<Integer> list = new CopyOnWriteArrayList<>();
//        list.add(1);
//        list.add(2);
//        list.add(3);
//        try{
//            for(Integer i : list){
//                list.add(6);
//            }
//        }catch (ConcurrentModificationException e){
//            System.out.println(e);
//        }

/*
        Map<String,String> map = new HashMap<>();
        map.put("a","b");
        map.put("c","d");

        Iterator<Map.Entry<String,String>> it = map.entrySet().iterator();
    while(it.hasNext()){
        Map.Entry<String,String> m = it.next();
        System.out.println("Processing: " + m);
        if(m.getKey().equals("c")){
            map.put("e","f");
        }
    }*/





//        Thread t1 = new Thread(new printtask(0));
//        Thread t2 = new Thread(new printtask(1));
//
//        t1.start();
//        t2.start();


//        //Queue<City>
//        //Benaglore--queue1
//        //Belgum--q2
//        //Bombay--q3
//        //
//
//
//        Map<String, String> map = new HashMap<>();
//
//        map.put("a","b");
//        map.put("c","d");
//        try{
//            for(Map.Entry<String, String> m:map.entrySet()){
//
//               // map.put(m.getKey(),"f");
//                //map.put("a","f");
//
//            }
//        }catch (ConcurrentModificationException e){
//            System.out.println(e);
//        }
//        map.entrySet().forEach(System.out::println);

    }
}

class printtask implements Runnable{

     static int count=0;

    int threadId;

    final static Object lock = new Object();

    printtask(int threadId){
        this.threadId=threadId;
    }


    @Override
    public void run() {
        while(count<20){
        //for(int i=0;i<20;i++){
            synchronized (lock){
                if(count%2==threadId){
                    System.out.println(count);
                    count++;
                    lock.notify();

                }else{
                    try{
                        lock.wait();
                    }catch (Exception e){
                        System.out.println(e);
                    }
            }

            }


        }


    }
}
