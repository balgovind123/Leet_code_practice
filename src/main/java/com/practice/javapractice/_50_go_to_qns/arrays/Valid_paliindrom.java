package com.practice.javapractice._50_go_to_qns.arrays;
/*
Given a string, determine if it is a palindrome, considering only alphanumeric characters
and ignoring cases.
For example,
"A man, a plan, a canal: Panama" is a palindrome.
"race a car" is not a palindrome.
 */
public class Valid_paliindrom {


    public static void main(String[] args) {
        String word = "A man, a plan, a canal: Panama";
//        String word ="race a car";
        String lowercase = word.toLowerCase();
        int left=0,right = word.length()-1;
        int n = word.length();
        boolean flag = false;
        for(int i=0;i<(n/2);i++){
            System.out.println(lowercase.charAt(left)+"="+lowercase.charAt(right));
            //System.out.println();
            if (!Character.isLetterOrDigit(lowercase.charAt(left))) {left++;continue;}
            if (!Character.isLetterOrDigit(lowercase.charAt(right))) {right--;continue;}
            if(lowercase.charAt(left) == lowercase.charAt(right) && left<right){
                flag = true;
                left++;
                right--;
            }else{
                flag = false;
            }
        }
        if(flag){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
    }
}
