package com.practice.javapractice.leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Problem Statement
Given a collection of intervals, merge all overlapping intervals and return the non-overlapping intervals sorted by their starting points.

Example
Input:
[[1,3],[2,6],[8,10],[15,18]]
Output:
[[1,6],[8,10],[15,18]]

Input:
[[1,4],[4,5]]
Output:
[[1,5]]
 */
public class OverlapIntervals {
    public static void main(String[] args) {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] res = mergeOverLapping(intervals);
        for(int [] r : res){
            System.out.println(Arrays.toString(r));
        }
    }

    private static int[][] mergeOverLapping(int[][] intervals) {
        List<int []> list = new ArrayList();

        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));

        int currentInternal[] = intervals[0];
        list.add(currentInternal);
        for(int[] interval: intervals){

            int currentStart= currentInternal[0];
            int currentEnd= currentInternal[1];
            int nextStart= interval[0];
            int nextEnd= interval[1];


            if(nextStart<=currentEnd){
                currentInternal[1]=Math.max(currentEnd,nextEnd);
            }else{
                currentInternal = interval;
                list.add(currentInternal);
            }

        }

        return list.toArray(new int[list.size()][]);
    }
}
