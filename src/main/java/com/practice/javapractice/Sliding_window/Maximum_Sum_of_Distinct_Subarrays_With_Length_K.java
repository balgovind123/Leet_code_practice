package com.practice.javapractice.Sliding_window;

import java.util.HashSet;
import java.util.Set;

/*
You are given an integer array nums and an integer k. Find the maximum subarray sum of all the subarrays of nums that meet the following conditions:

The length of the subarray is k, and
All the elements of the subarray are distinct.
Return the maximum subarray sum of all the subarrays that meet the conditions. If no subarray meets the conditions, return 0.

A subarray is a contiguous non-empty sequence of elements within an array.



Example 1:

Input: nums = [1,5,4,2,9,9,9], k = 3
Output: 15
Explanation: The subarrays of nums with length 3 are:
- [1,5,4] which meets the requirements and has a sum of 10.
- [5,4,2] which meets the requirements and has a sum of 11.
- [4,2,9] which meets the requirements and has a sum of 15.
- [2,9,9] which does not meet the requirements because the element 9 is repeated.
- [9,9,9] which does not meet the requirements because the element 9 is repeated.
We return 15 because it is the maximum subarray sum of all the subarrays that meet the conditions
Example 2:

Input: nums = [4,4,4], k = 3
Output: 0
Explanation: The subarrays of nums with length 3 are:
- [4,4,4] which does not meet the requirements because the element 4 is repeated.
We return 0 because no subarrays meet the conditions.
 */
public class Maximum_Sum_of_Distinct_Subarrays_With_Length_K {
    public static void main(String[] args) {
        int []nums = {1,5,4,2,9,9,9};
        int k = 3;
        System.out.println(findMaxSum(nums,k));

    }

    private static int findMaxSum(int[] nums, int k) {
        int j=0,  n= nums.length;
        int i=0;
        int windowSum=0;
        int MaxSum = Integer.MIN_VALUE;
        Set<Integer> set = new HashSet<>();
            while(j<n){
                // If duplicate is found, shrink the window from the left
                while (set.contains(nums[j])) {
                    set.remove(nums[i]);
                    windowSum -= nums[i];
                    i++;
                }
                set.add(nums[j]);
                windowSum+=nums[j];
                if(j-i+1<k){
                    j++;
                }else if(j-i+1==k){
                    set.remove(nums[i]);
                    MaxSum = Math.max(windowSum,MaxSum);
                    windowSum-=nums[i];
                    i++;
                    j++;
                }
            }
            return MaxSum;
    }
}
