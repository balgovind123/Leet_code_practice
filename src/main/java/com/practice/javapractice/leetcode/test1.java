package com.practice.javapractice.leetcode;

public class test1 {
    public static void main(String[] args) {
        int nums[]= {1,2,2,3,3,3};
        lowerBoudn(nums);
    }

    private static void lowerBoudn(int[] nums) {


        int mid = (nums[0]+nums[nums.length-1])/2;
        int n = nums.length;
        binarySearch1(nums,mid,n-1);
    }

    private static void binarySearch1(int[] nums, int mid, int high) {



        if(mid<high){
            binarySearch1(nums,mid+1,high);
        }else{
            binarySearch1(nums,0,mid);
        }



    }
}
