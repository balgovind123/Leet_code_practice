package com.practice.javapractice.leetcode.company.oracle;

import java.util.Arrays;

/*
You are given an integer array coins representing coins of different denominations and an integer amount representing a total amount of money.

Return the fewest number of coins that you need to make up that amount.
If that amount of money cannot be made up by any combination of the coins, return -1.

You may assume that you have an infinite number of each kind of coin.



Example 1:

Input: coins = [1,2,5], amount = 11
Output: 3
Explanation: 11 = 5 + 5 + 1
 */
public class coin_change {
    public static void main(String[] args) {
        int [] coins = {1,2,5};
        int amount=11;
        int dp[]=new int[amount+1];
        Arrays.fill(dp,amount+1);
           dp[0]=0;
        for(int am=1;am<=amount;am++){
            for(int i=0;i<coins.length;i++){
                if(am-coins[i]>=0){
                    dp[am]=Math.min(dp[am],dp[am-coins[i]]+1);
                }

            }
        }
        int re= dp[amount]==amount+1?-1:dp[amount];
        System.out.println(re);
    }
}
