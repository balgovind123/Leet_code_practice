package com.practice.javapractice.leetcode.problems;
/*
Input: s1 = “ABC”, s2 = “ACD”
Output: 2
Explanation: The longest subsequence which is present in both strings is “AC”.


Input: s1 = “AGGTAB”, s2 = “GXTXAYB”
Output: 4
Explanation: The longest common subsequence is “GTAB”.


Input: s1 = “ABC”, s2 = “CBA”
Output: 1
Explanation: There are three longest common subsequences of length 1, “A”, “B” and “C”.


 */
public class LCS_Memorized {
    static int t[][];
    public static void main(String[] args) {
        String s1 = "AGGTAB";
        String s2 = "GXTXAYB";
        int m = s1.length();
        int n = s2.length();
        t = new int[m+1][n+1];
        for(int i=0;i<=m;i++){
            for(int j=0;j<=n;j++){
                t[i][j]=-1;
            }
        }
        System.out.println(findLCSMemo(s1,s2,m,n));

    }

    private static int findLCSMemo(String s1, String s2, int m, int n) {

        if(m==0 || n==0){
            return 0;
        }
         if(t[m][n]!=-1){
             return t[m][n];
         }
         if(s1.charAt(m-1)==s2.charAt(n-1)){
              t[m][n]=1+findLCSMemo(s1,s2,m-1,n-1);
         }else{
              t[m][n]=Math.max(findLCSMemo(s1,s2,m-1,n),findLCSMemo(s1,s2,m,n-1));
         }
        return t[m][n];
    }
}
