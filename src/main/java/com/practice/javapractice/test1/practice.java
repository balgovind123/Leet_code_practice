package com.practice.javapractice.test1;

import java.util.*;

/*
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3.
 */
public class practice {
    public static void main(String[] args) {
        int[] arr = {-1, 0, 1, 2, -1, -4};
        int target = 0;

//        _3Sum(arr,target);
        System.out.println(_3Sum(arr,target));
    }

    static List<List<Integer>> _3Sum(int[] arr, int target){
        int n = arr.length;
        int sum=0;
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<n-1;i++){
            int left=0;
            int right = i+1;

            while(left<right){
                sum= arr[left]+arr[right]+arr[i];
                if(sum==target){
                    ans.add(Arrays.asList(arr[i],arr[left],arr[right]));
                    while(left<right && arr[left]<=arr[right])left++;
                    while(left<right && arr[left]>=arr[right])right--;
                }

                if(left<right)left++;
                else right--;
            }
        }
        return ans;
    }
}
