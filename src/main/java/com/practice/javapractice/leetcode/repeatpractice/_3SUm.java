package com.practice.javapractice.leetcode.repeatpractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class _3SUm {
    public static void main(String[] args) {
//        int[] nums = {-1, 0, 1, 2, -1, -4};
//        int target = 0;
//
//
//        List<List<Integer>> result = re_find3Sum(nums, target);
//        System.out.println(result);
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int left = 0, right = nums.length - 1;
        int target = 0;
//        int res = _find_k_rotated_search(left, right, target, nums);
//        System.out.println(res);
//        _find_k_rotated_search();
    }

//    private static int _find_k_rotated_search(int left, int right, int target, int[] nums) {
//    while (left<right){
//        if()
//
//    }
//    return
//    }

    int binary_Search(int left, int right, int target, int[] nums){

        int mid=(left+right)/2;
        if(nums[mid]==target){
            return mid;
        }
        if(nums[mid]>target){
            left=mid+1;
        }else{
            right=mid-1;
        }

        return mid;
    }



    private static List<List<Integer>> re_find3Sum(int[] nums,int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        for(int i=0;i<nums.length-2;i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            int left=i+1,right=nums.length-1;

            while(left<right){
                int sum= nums[i]+nums[left]+nums[right];

                if(sum==target){
                    res.add(Arrays.asList(nums[i],nums[left],nums[right]));


                    if(left<target && nums[left]==nums[left+1]){
                    left++;
                    }

                    if(left<target && nums[right]==nums[right-1]){
                        right--;
                    }
                left++;
                    right--;
                }else if(sum<target){
                    left++;
                }else{
                    right--;
                }
            }
        }
        return res;
    }


}
