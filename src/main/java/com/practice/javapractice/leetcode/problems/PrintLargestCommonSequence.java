//package com.practice.javapractice.leetcode.problems;
//
//
///*
//Input: s1 = “ABC”, s2 = “ACD”
//Output: AC
//Explanation: The longest subsequence which is present in both strings is “AC”.
//
//
//Input: s1 = “AGGTAB”, s2 = “GXTXAYB”
//Output: GTAB
//Explanation: The longest common subsequence is “GTAB”.
//
//
//Input: s1 = “ABC”, s2 = “CBA”
//Output: 1
//Explanation: There are three longest common subsequences of length 1, “A”, “B” and “C”.
//
//
// */
//public class PrintLargestCommonSequence {
//    public static void main(String[] args) {
//        String s1= "AGGTAB";
//        String s2= "GXTXAYB";
//        int m= s1.length();
//        int n= s2.length();
//        int t[][]=new int[m+1][n+1];
//        findLCSMatrix(s1,s2,s1.length(),s2.length(), t);
//        System.out.println(printLCS(s1,s2,s1.length(),s2.length()));
//    }
//
//    private static int[][] findLCSMatrix(String s1, String s2, int m, int n, int[][] t) {
//
//        if(m==0 || n==0){
//            return t;
//        }
//        if(s1.charAt(m-1)==s2.charAt(n-1)){
//            t[m-1][n-1]=1+t[s1.length()-1][s2.length()-1];
//        }else{
//            return Math.max(findLCSMatrix(s1,s2,s1.length()-1,s2.length(), t),findLCSMatrix(s1,s2,s1.length(),s2.length()-1, t));
//        }
//
//        return t;
//    }
//
//    private static String printLCS(String s1, String s2, int m, int n) {
//
//        int i=m,j=n;
//        String sb = "";
//        while(i>0 && j>0){
//            if(s1.charAt(i-1)==s2.charAt(j-1)){
//                sb.concat(String.valueOf(s1.charAt(i-1)));
//                i--;
//                j--;
//            }else{
////                if(s1.charAt(i-1)>){
////
////                }
//            }
//        }
//        return sb;
//    }
//}
