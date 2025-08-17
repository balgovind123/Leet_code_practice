package com.practice.javapractice.leetcode.problems;

import java.util.Arrays;

/*
Example 1:

Input: nums = [1,2,3,4]
Output: [24,12,8,6]
Example 2:

Input: nums = [-1,1,0,-3,3]
Output: [0,0,9,0,0]
 */
public class ProductOfArrayExceptSelf {
    public static void main(String[] args) {
        int []nums = {1,2,3,4};
        productOFSelf(nums);
    }

    private static void productOFSelf(int[] nums) {

        int[] ans =new int[nums.length];
        Arrays.fill(ans,1);
        int curr=1;
        for(int i=0;i<nums.length;i++){
            ans[i]*=curr;
            curr*=nums[i];
        }
        curr=1;
        for(int i=nums.length-1;i>=0;i--){
            ans[i]*=curr;
            curr*=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            System.out.println(ans[i]);
        }





    }
}
