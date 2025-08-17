package com.practice.javapractice.leetcode.company.walmart;

import java.util.HashMap;
import java.util.Map;

/*
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3.
 */
public class longest_substring_without_repeating {
    public static void main(String[] args) {
        String s = "abcabcbb";
        Map<Character,Integer> chars = new HashMap<>();

        int left=0,right=0,maxlen=0;

        while (right<s.length()){
            char r = s.charAt(right);
            chars.put(r,chars.getOrDefault(r,0)+1);

            if(chars.get(r)>1){
                char l = s.charAt(left);
                chars.put(l,chars.get(l)-1);
                left++;
            }
            maxlen = Math.max(maxlen,right-left+1);
            right++;
        }
        System.out.println(maxlen);
        System.out.println(chars);
    }
}
