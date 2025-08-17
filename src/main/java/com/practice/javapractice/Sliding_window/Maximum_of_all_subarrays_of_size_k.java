package com.practice.javapractice.Sliding_window;

import java.util.*;


/*
Steps explaination
1. // Remove elements smaller than current from rear
2. // Remove front if it’s out of window
3. // Add to result once we have a complete window
 */

/*
Sliding Window Maximum (Maximum of all subarrays of size K)
Last Updated : 25 Feb, 2025
Given an array arr[] of integers and an integer k, your task is to find the maximum value for each contiguous subarray of size k. The output should be an array of maximum values corresponding to each contiguous subarray.

Examples :

Input: arr[] = [1, 2, 3, 1, 4, 5, 2, 3, 6], k = 3
Output: [3, 3, 4, 5, 5, 5, 6]
Explanation:
1st contiguous subarray = [1 2 3] max = 3
2nd contiguous subarray = [2 3 1] max = 3
3rd contiguous subarray = [3 1 4] max = 4
4th contiguous subarray = [1 4 5] max = 5
5th contiguous subarray = [4 5 2] max = 5
6th contiguous subarray = [5 2 3] max = 5
7th contiguous subarray = [2 3 6] max = 6

Input: arr[] = [5, 1, 3, 4, 2, 6], k = 1
Output: [5, 1, 3, 4, 2, 6]
Explanation: When k = 1, each element in the array is its own subarray, so the output is simply the same array.

Input: arr[] = [1, 3, 2, 1, 7, 3], k = 3
Output: [3, 3, 7, 7]
 */
public class Maximum_of_all_subarrays_of_size_k {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 1, 4, 5, 2, 3, 6}, k = 3;
        maxInSubarrays(arr,k);
    }
    /* Brute force
    public static void maxInSubarrays(int[] arr, int k) {
    int n = arr.length;
    int i = 0, j = 0;
    List<Integer> ans = new ArrayList<>();

    while (j < n) {
        // Expand window
        if (j - i + 1 < k) {
            j++;
        }
        else if (j - i + 1 == k) {
            // Process window
            int max = Integer.MIN_VALUE;
            for (int x = i; x <= j; x++) {
                max = Math.max(max, arr[x]);
            }
            ans.add(max);

            // Slide window
            i++;
            j++;
        }
    }
    System.out.println(ans);
}

     */

    public static void maxInSubarrays(int[] arr, int k) {
        Deque<Integer> dq = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            // Remove elements smaller than current from rear
            while (!dq.isEmpty() && arr[dq.peekLast()] < arr[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            // Remove front if it’s out of window
            if (dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Add to result once we have a complete window
            if (i >= k - 1) {
                ans.add(arr[dq.peekFirst()]);
            }
        }

        System.out.println(ans);
    }

}
