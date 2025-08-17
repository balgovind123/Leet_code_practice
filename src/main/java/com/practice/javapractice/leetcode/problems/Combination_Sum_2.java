package com.practice.javapractice.leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/*
Given a collection of candidate numbers (candidates) and a target number (target), find all unique combinations in candidates where the candidate numbers sum to target.

Each number in candidates may only be used once in the combination.

Note: The solution set must not contain duplicate combinations.



Example 1:

Input: candidates = [10,1,2,7,6,1,5], target = 8
Output:
[
[1,1,6],
[1,2,5],
[1,7],
[2,6]
]
 */
public class Combination_Sum_2 {
    public static void main(String[] args) {
        int[] candidates = {10, 1, 2, 7, 6, 1, 5};
        int target = 8;
        List<List<Integer>> res = new ArrayList<>();
        LinkedList<Integer> temp = new LinkedList<>();

        Arrays.sort(candidates);
        backtracking_2(candidates, res,
                temp, 0, target);

        System.out.println(res);
    }

    private static void backtracking_2(int[] candidates, List<List<Integer>> res, LinkedList<Integer> temp, int start, int target) {

        if (target == 0) {
            res.add(new ArrayList<>(temp));
            return;
        } else if (target < 0) {
            return;
        }

        for (int i = start; i < candidates.length && target>=candidates[i]; i++) {
            if (i > start && candidates[i] == candidates[i - 1]) continue;
            temp.add(candidates[i]);
            backtracking_2(candidates, res, temp, i+1, target - candidates[i]);
            temp.removeLast();

        }


    }
}
