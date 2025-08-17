/*
package com.practice.javapractice.leetcode.repeatpractice;

public class LCS_MeMo {
    public static void main(String[] args) {
        String s1 = "AGGTAB";
        String s2 = "GXTXAYB";
        int m = s1.length();
        int n = s2.length();
        int t[][]=new int[m+1][n+1];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                t[i][j]=-1;
            }

        }
        System.out.println(findLCSLength(s1,s2,m,n,t));

    }

    private static int findLCSLength(String s1, String s2, int m, int n) {

        if(m==0 || n==0){
            return 0;
        }
        if(memo[m][n]!=-1){
            return memo[m][n];
        }

        if(s1.charAt(m-1)==s2.charAt(n-1)){
            memo[m][n] = 1+findLCSLength(s1,s2,m-1,n-1,memo);
        }
        else{
            memo[m][n]=Math.max(findLCSLength(s1,s2,m-1,n, memo),findLCSLength(s1,s2,m,n-1, memo));
        }

        return memo[m][n];



    }
}
*/
