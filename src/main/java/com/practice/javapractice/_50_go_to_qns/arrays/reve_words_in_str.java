package com.practice.javapractice._50_go_to_qns.arrays;
/*
Given an input string s, reverse the string word by word.
For example, given s = "the sky is blue", return "blue is sky the".
 */
public class reve_words_in_str {
    public static void main(String[] args) {
        String s = "the sky is blue";
        rev(s);
    }

    private static void rev(String s) {

        StringBuilder sb = new StringBuilder();
        String []words = s.split(" ");
        for(int i=words.length-1;i>0;i--){
            sb.append(words[i]);
            sb.append(" ");
        }
        System.out.println(sb);
    }
}
