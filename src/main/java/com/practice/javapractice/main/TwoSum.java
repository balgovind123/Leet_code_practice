package com.practice.javapractice.main;

import java.util.*;

/*
Given an array of integers nums and an integer target,
return indices of the two numbers such that they add up to target.
 */
public class TwoSum {
    public static void main(String[] args) {
        int []nums = {3,3};
        int target = 6;
        //List<Integer> res1= twoSumIndices(nums,target);
        //System.out.println(res1);
        int[] arr= twoSumIndicesUingHashMap(nums,target);
        System.out.println(Arrays.toString(arr));
    }
/*
This is Brute Force
 */
    private static List<Integer> twoSumIndices(int[] nums, int target) {

        Set<Integer> set = new HashSet<>();
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(target==nums[i]+nums[j]){
                    res.add(i);
                    res.add(j);
                }
            }

        }
         return res;

    }
    /*
    using hashmap with o(n)
     */

    private static int [] twoSumIndicesUingHashMap(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int diff = target-nums[i];
            if(map.containsKey(diff)){
                return new int[]{map.get(diff),i};
            }
            map.put(diff,i);
        }
        return new int[]{};
    }
}
