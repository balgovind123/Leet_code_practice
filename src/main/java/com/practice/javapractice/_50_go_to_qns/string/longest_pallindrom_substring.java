package com.practice.javapractice._50_go_to_qns.string;

/*
Given a string s, return the longest
palindromic
substring
 in s.
Example 1:

Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.
 */
public class longest_pallindrom_substring {
    public static void main(String[] args) {
        String s = "babad";
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            int oddlength = findMiddle(s, i, i);
            int evenlength = findMiddle(s, i, i + 1);
            int len = Math.max(oddlength, evenlength);
            if (len > (end - start)) {
                start = i - (len - 1) / 2;
                end = i +len / 2;
            }

        }
        System.out.println(s.substring(start, end + 1));
    }

    private static int findMiddle(String s, int left, int right) {

        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            right++;
            left--;
        }
        return right - left - 1;
    }


}
