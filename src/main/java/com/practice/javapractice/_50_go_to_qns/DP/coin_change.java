package com.practice.javapractice._50_go_to_qns.DP;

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
        System.out.println(findCoins(coins));


//        Arrays.fill(minCoinDP,amount+1);
//        minCoinDP[0]=0;
//        for(int am=1;am<=amount;am++){
//            for(int i=0;i<coins.length;i++){
//                if(am-coins[i]>=0){
//                    minCoinDP[am]=Math.min(minCoinDP[am],minCoinDP[am-coins[i]]+1);
//                }
//
//            }
//        }
//        int re= minCoinDP[amount]==amount+1?-1:minCoinDP[amount];
//        System.out.println(re);
    }

    private static int findCoins(int[] coins) {
        int amountTarget=11;
        int[] minCoinDP =new int[amountTarget+1];

        for(int amount=1;amount<=amountTarget;amount++){
            minCoinDP[amount]=Integer.MAX_VALUE;
            for(int coin: coins){
                if(amount>=coin && minCoinDP[amount-coin]!=Integer.MAX_VALUE ){
                    minCoinDP[amount] = Math.min(1+minCoinDP[amount-coin], minCoinDP[amount]);
                }
            }
            if(minCoinDP[amountTarget]==Integer.MAX_VALUE){
                return -1;
            }
        }
        return minCoinDP[amountTarget];
    }
}
