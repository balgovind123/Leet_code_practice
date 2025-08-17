package com.practice.javapractice.leetcode.company.jpmorgan;

/*
Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.
 */
public class longest_pallidrome_substring {
    public static void main(String[] args) {
        String s = "babad";

        int start = 0, end=0;

        for (int i = 0; i < s.length(); i++) {
            int odd = findMiddlepo(s, i, i);
            int even = findMiddlepo(s, i, i + 1);
            int len = Math.max(odd, even);
            if (len > (end - start)) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }

        }
        System.out.println(s.substring(start , end+1));

    }

    private static int findMiddlepo(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }
}