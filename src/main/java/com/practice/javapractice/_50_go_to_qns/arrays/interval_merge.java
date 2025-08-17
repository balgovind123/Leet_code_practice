package com.practice.javapractice._50_go_to_qns.arrays;

import java.util.*;

/*
Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
Output: [[1,6],[8,10],[15,18]]
Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].

 */
public class interval_merge {
    public static void main(String[] args) {
        int [][] arr = {{1,3},{2,6},{8,10},{15,18}};

        int [][] res =  mergeinterval(arr);

        for(int a[]: res){
            System.out.println(Arrays.toString(a));
        }
    }

    private static int [][] mergeinterval(int[][] intervals) {

        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        List<int[]> merged = new ArrayList<>();
        int []curr = intervals[0];
        merged.add(curr);
        for(int [] interval:intervals){
            int currEnd= curr[1];
            int currStart = curr[0];
            int nextEnd=interval[1];
            int nextStart = interval[0];

            if(currEnd>=nextStart){
                curr[1]=Math.max(currEnd,nextEnd);
            }else{
                curr=interval;
                merged.add(curr);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
}
