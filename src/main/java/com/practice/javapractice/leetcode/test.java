package com.practice.javapractice.leetcode;

import java.util.Arrays;

public class test {
    public static void main(String[] args) {
        int nums[] = {2,2,3,4};
        productArray(nums);

    }

    private static void productArray(int[] nums) {

        int ans[]=new int[nums.length];
        Arrays.fill(ans,1);
        int curr=1;
        int n= nums.length;

        for(int i=0;i<n;i++){
            ans[i]*=curr;
            curr*=nums[i];
        }
        curr=1;
        for(int i=n-1;i>=0;i--){
            ans[i]*=curr;
            curr*=nums[i];
        }

        for(int i=0;i<n;i++){
            System.out.println(ans[i]);
        }

    }
}
