package com.practice.javapractice.leetcode.problems;
/*
Input: s1 = “GeeksforGeeks”, s2 = “GeeksQuiz”
Output : 5
Explanation:
The longest common substring is “Geeks” and is of length 5.


Input: s1 = “abcdxyz”, s2 = “xyzabcd”
Output : 4
Explanation:
The longest common substring is “abcd” and is of length 4.


Input: s1 = “abc”, s2 = “”
Output : 0.
 */
public class LargestCommonSubString {
    static String  result="";
    public static void main(String[] args) {
        String s1 = "GeeksforGeeks";
        String s2 = "GeeksQuiz";
        int m= s1.length();
        int n= s2.length();
        int memo[][] = new int[m+1][n+1];
        for(int i=0;i<=m;i++){
            for(int j=0;j<=n;j++){
                memo[i][j]=-1;
            }
        }

        findLengthOfString(s1,s2,m-1,n-1,0,memo);

        StringBuilder lcs = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                lcs.insert(0, s1.charAt(i - 1));
                i--;
                j--;
            } else if (memo[i - 1][j] > memo[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        System.out.println(lcs);

    }

    private static int findLengthOfString(String s1, String s2, int m, int n, int count, int[][] memo) {
        if(m<0 || n<0) return count;
        if(memo[m][n]==-1 ){
            return memo[m][n];
        }
        int currCount = count;
        if(s1.charAt(m-1)==s2.charAt(n-1)){
            currCount = findLengthOfString(s1,s2,m-1,n-1,count+1,memo);
//
//            if(currCount> result.length()){
//                result = s1.substring(m-currCount+1,m+1);
//            }
        }
        int withoutcurrCount1 = findLengthOfString(s1,s2,m-1,n,0,memo);
        int withoutcurrCount2 = findLengthOfString(s1,s2,m,n-1,0,memo);


        memo[m][n] = Math.max(currCount,Math.max(withoutcurrCount1,withoutcurrCount2));


//        if(count==0){
//            memo[m][n]=maxCount;
//        }
        return memo[m][n];

    }
}
