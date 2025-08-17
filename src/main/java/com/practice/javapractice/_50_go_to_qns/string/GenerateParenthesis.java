package com.practice.javapractice._50_go_to_qns.string;

import java.util.ArrayList;
import java.util.List;

/*
Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.



Example 1:

Input: n = 3
Output: ["((()))","(()())","(())()","()(())","()()()"]
Example 2:

Input: n = 1
Output: ["()"
 */
public class GenerateParenthesis {
    public static void main(String[] args) {
        int n=3;
        List<String> ans = new ArrayList<>();
        makeParen(0,0,"",ans, n);
        System.out.println(ans);
    }

    private static void makeParen(int open, int close, String s, List<String> ans, int n) {

    if(s.length()==2*n){
        ans.add(s);
        return;
    }

    if(open<n){
        makeParen(open+1,close,s+"(",ans,n);
    }
if(close<open){
    makeParen(open,close+1,s+")",ans,n);
}

    }
}
