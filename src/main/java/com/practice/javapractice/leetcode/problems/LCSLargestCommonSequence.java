package com.practice.javapractice.leetcode.problems;

import static java.lang.Math.max;

/*
Input: s1 = “ABC”, s2 = “ACD”
Output: 2
Explanation: The longest subsequence which is present in both strings is “AC”.


Input: s1 = “AGGTAB”, s2 = “GXTXAYB”
Output: 4
Explanation: The longest common subsequence is “GTAB”.


Input: s1 = “ABC”, s2 = “CBA”
Output: 1
Explanation: There are three longest common subsequences of length 1, “A”, “B” and “C”.


 */
public class LCSLargestCommonSequence {
    public static void main(String[] args) {
        String s1 = "ABC";
        String s2 = "CBA";
        int m = s1.length();
        int n = s2.length();
        int res = findLCS(s1, s2, m, n);
        System.out.println(res);
    }

    private static int findLCS(String s1, String s2, int m, int n) {
        if (m == 0 || n == 0)
            return 0;

        if (s1.charAt(m - 1) == s2.charAt(n - 1)) {
            return 1 + findLCS(s1, s2, m - 1, n - 1);
        } else {
            return max(findLCS(s1, s2, m - 1, n), findLCS(s1, s2, m, n - 1));
        }


    }
}
