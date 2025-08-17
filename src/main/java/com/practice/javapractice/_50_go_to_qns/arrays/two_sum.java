package com.practice.javapractice._50_go_to_qns.arrays;

import java.util.HashSet;
import java.util.Set;

/*
Given an array of integers, find two numbers such that they add up to a specific target
number.
O(n) runtime, O(n) space –
 */
public class two_sum {
    public static void main(String[] args) {
        int nums[] = {4,2,5,3,1,9,7};
        int target = 10;
        findSum(nums,target);
    }

    private static void findSum(int[] nums, int target) {

        Set<Integer> set = new HashSet<>();

        for(int n :nums){
            int rem = target-n;
            if(set.add(rem)){
                System.out.println("nums are {} {}"+n+"="+rem);
            }
            set.add(n);
        }

    }
}
