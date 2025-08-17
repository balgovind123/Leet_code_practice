package com.practice.javapractice.leetcode.company.jpmorgan;

import java.util.Stack;

public class valid_parenthesis {
    public static void main(String[] args) {
        String s = "()[(]{})";

        System.out.println(isValidParenthesis(s));

    }

    private static boolean isValidParenthesis(String s) {

        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (!isMatchingPair(top, c)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    private static boolean isMatchingPair(char opening, char closing) {
        return (opening == '(' && closing == ')') ||
                (opening == '[' && closing == ']') ||
                (opening == '{' && closing == '}');
    }
}
