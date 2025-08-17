package com.practice.javapractice.Sliding_window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*Explaination
Create a frequency map of pat.

Slide a window over the main string, and for each incoming character, decrease its count in the map.

When a character’s count hits 0, it means you have matched all required occurrences of that character.

When count becomes 0, it means the current window is a valid anagram.
 */




/*
Given a word pat and a text txt. Return the count of the occurrences of anagrams of the word in the text.

Example 1:

Input: txt = "forxxorfxdofr", pat = "for"
Output: 3
Explanation: for, orf and ofr appears in the txt, hence answer is 3.
Example 2:

Input: txt = "aabaabaa", pat = "aaba"
Output: 4
Explanation: aaba is present 4 times in txt.
 */
public class Count_occurenece_of_anagrams {
    public static void main(String[] args) {
        String txt = "forxxorfxdofr", pat = "for";
        System.out.println(countAnagrams(txt,pat));
    }

    private static List<Integer> countAnagrams(String txt, String pat) {
        Map<Character, Integer> map = new HashMap<>();
        for(int i=0;i<pat.length();i++){
            map.put(pat.charAt(i),map.getOrDefault(pat.charAt(i),0)+1);
        }


        int j=0;
        int count=map.size();
        int i=0;
        int k = pat.length();
        List<Integer> list = new ArrayList<>();
        while(j<txt.length()) {
            char ch = txt.charAt(j);
            if (map.containsKey(ch)) {
                int a = map.get(ch);
                map.put(ch, --a);
                if(a==0){
                    count--;
                }
            }

            if(j-i+1<k){
                j++;

            }else if(j-i+1==k){
                if(count==0){
                    list.add(i);
                }

                char c = txt.charAt(i);
                if(map.containsKey(c)){
                    int v = map.get(c);
                    map.put(c,++v);
                    if(v==1){
                        count++;
                    }
                }
                i++;
                j++;
            }
        }
        return list;
    }
}
