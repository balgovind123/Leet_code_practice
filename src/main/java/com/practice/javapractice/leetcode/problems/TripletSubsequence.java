package com.practice.javapractice.leetcode.problems;
/*
Example 1:

Input: nums = [1,2,3,4,5]
Output: true
Explanation: Any triplet where i < j < k is valid.
Example 2:

Input: nums = [5,4,3,2,1]
Output: false
Explanation: No triplet exists.
Example 3:

Input: nums = [2,1,5,0,4,6]
Output: true
Explanation: The triplet (3, 4, 5) is valid because nums[3] == 0 < nums[4] == 4 < nums[5] == 6.
 */
public class TripletSubsequence {
    public static void main(String[] args) {
        int []nums = {1,2,3,4,5,0};
        System.out.println(findTriplet(nums));
    }

    private static boolean findTriplet(int[] nums) {
        int min1=Integer.MAX_VALUE;
        int min2=Integer.MAX_VALUE;

    for(int n :nums){
        if(n<min1) min1=n;
        else if(n<min2) min2=n;
        else return true;
    }
    return false;
    }
}
