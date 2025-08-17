package com.practice.javapractice._50_go_to_qns.arrays;

import java.util.ArrayList;
import java.util.List;
/*
Example 1:

Input: intervals = [[1,3],[6,9]], newInterval = [2,5]
Output: [[1,5],[6,9]]
Example 2:

Input: intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
Output: [[1,2],[3,10],[12,16]]
Explanation: Because the new interval [4,8] overlaps with [3,5],[6,7],[8,10].

 */
public class insert_interval {
}

class Solution11 {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> list = new ArrayList<>();
        int nextEnd = newInterval[1];
        int nextStart = newInterval[0];

        for(int[] interval : intervals){
            int currEnd = interval[1];
            int currStart = interval[0];
            if(newInterval == null ||currEnd < nextStart){
                list.add(interval);
            } else if(nextEnd < currStart){
                list.add(newInterval);
                list.add(interval);
                newInterval = null;
            } else {
                nextStart = Math.min(nextStart, currStart);
                nextEnd = Math.max(nextEnd, currEnd);
            }
        }
        if(newInterval != null){
            list.add(newInterval);
        }
        return list.toArray(new int[list.size()][]);
    }
}