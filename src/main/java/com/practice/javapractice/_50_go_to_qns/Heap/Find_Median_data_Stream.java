package com.practice.javapractice._50_go_to_qns.Heap;

import java.util.PriorityQueue;
import java.util.Queue;

public class Find_Median_data_Stream {
    public static void main(String[] args) {
        findMedian fMedian = new findMedian();
        fMedian.add(1);
    }
}

class findMedian{


    Queue<Integer> smallqueue;
    Queue<Integer> largequeue;
    findMedian(){
        smallqueue = new PriorityQueue<>((a,b)->(a-b));
        largequeue = new PriorityQueue<>((a,b)->b-a);

    }



    public void add(int num) {
        smallqueue.add(num);
        if( smallqueue.size()-largequeue.size()>1 || !largequeue.isEmpty() && smallqueue.peek()>largequeue.peek()){
            largequeue.add(smallqueue.poll());
        }
        if(largequeue.peek()>smallqueue.peek()){
            smallqueue.add(largequeue.poll());
        }

    }

    public double findMedian(){
        if(smallqueue.size()==largequeue.size()){
            return (double) (smallqueue.peek()+largequeue.peek())/2;
        }else if(smallqueue.size()>largequeue.size()){
            return (double) smallqueue.peek();
        }else{
          return (double) largequeue.peek();
        }
    }
}