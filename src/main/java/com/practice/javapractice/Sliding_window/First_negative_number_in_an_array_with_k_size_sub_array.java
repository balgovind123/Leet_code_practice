package com.practice.javapractice.Sliding_window;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
Given an array arr[]  and a positive integer k, find the first negative integer for each and every window(contiguous subarray) of size k.

Note: If a window does not contain a negative integer, then return 0 for that window.

Examples:

Input: arr[] = [-8, 2, 3, -6, 10] , k = 2
Output: [-8, 0, -6, -6]
Explanation:
Window [-8, 2] First negative integer is -8.
Window [2, 3] No negative integers, output is 0.
Window [3, -6] First negative integer is -6.
Window [-6, 10] First negative integer is -6.
 */
public class First_negative_number_in_an_array_with_k_size_sub_array {
    public static void main(String[] args) {
        int  arr[] = {-8, 2, 3, -6, 10} ; int k = 2;
        List<Integer> res = findFirstNegavtiveNum(arr,k);
        System.out.println(res);

    }

    private static List<Integer> findFirstNegavtiveNum(int[] arr, int k) {

        int j=0, n = arr.length;
        int i=0;
        Queue<Integer> queue = new LinkedList<>();
        List<Integer> list = new ArrayList<>();
        while(j<n){
            if(arr[j]<0){
                queue.add(arr[j]);
            }
            if(j-i+1<k){
                j++;
            }else if(j-i+1==k){
                if(queue.isEmpty()){
                    list.add(0);
                }else{
                    list.add(queue.peek());
					if(arr[i] == queue.peek())
						queue.poll();
                }
                i++;
                j++;
            }

        }
return list;

    }
}
