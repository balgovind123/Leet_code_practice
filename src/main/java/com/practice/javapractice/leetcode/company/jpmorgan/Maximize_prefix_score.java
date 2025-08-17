package com.practice.javapractice.leetcode.company.jpmorgan;

import java.util.*;

/*
Example 1:

Input: nums = [2,-1,0,1,-3,3,-3]
Output: 6
Explanation: We can rearrange the array into nums = [2,3,1,-1,-3,0,-3].
prefix = [2,5,6,5,2,2,-1], so the score is 6.
It can be shown that 6 is the maximum score we can obtain.
Example 2:

Input: nums = [-2,-3,0]
Output: 0
Explanation: Any rearrangement of the array will result in a score of 0.
 */
public class Maximize_prefix_score {
    public static void main(String[] args) {
        int []nums = {2,-1,0,1,-3,3,-3};
        Arrays.sort(nums);

        long sum = 0;
        int count = 0;
        for(int i=nums.length-1; i>=0; i--){
            sum += nums[i];
            if(sum > 0) count++;
            else break;
        }
        System.out.println( count);

    }
}
