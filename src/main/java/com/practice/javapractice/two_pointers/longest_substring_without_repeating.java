package com.practice.javapractice.two_pointers;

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

        int left=0,right=0,maxlen=0,start=0;

        while (right<s.length()){
            char r = s.charAt(right);
            chars.put(r,chars.getOrDefault(r,0)+1);

            if(chars.get(r)>1){
                char l = s.charAt(left);
                chars.put(l,chars.get(l)-1);
                left++;
            }
            // Update max length and starting index
            if (right - left + 1 > maxlen) {
                maxlen = right - left + 1;
                start = left;
            }
            right++;
        }

        String longestSubstring = s.substring(start, start + maxlen);
        System.out.println("Max Length: " + maxlen);
        System.out.println("Substring: " + longestSubstring);
    }
}
