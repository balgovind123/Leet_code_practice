package com.practice.javapractice._50_go_to_qns.Heap;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

public class K_frequent_element {
    public static void main(String[] args) {
        int []nums = {1,1,1,2,2,3};
        int k = 2;
        findKFrequent(nums,k);
    }

    private static void findKFrequent(int[] nums, int k) {


        Map<Integer,Integer> map = new HashMap<>();
        Queue<Integer> heap = new PriorityQueue<>(
                (a,b)->map.get(a)-map.get(b)
        );

        int ans[] = new int[k];
        for(int num :nums){
        map.put(num,map.getOrDefault(num,0)+1);
        }

        for(int num:map.keySet()){
            heap.add(num);
            if(heap.size()>k){
                heap.poll();
            }
        }
        for(int i=k-1;k>0;k--){
            ans[i]=heap.poll();
            //System.out.println(heap.poll());
        }

    }
}
