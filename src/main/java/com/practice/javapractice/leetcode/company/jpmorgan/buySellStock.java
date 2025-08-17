package com.practice.javapractice.leetcode.company.jpmorgan;
/*
Example 1:

Input: prices = [7,1,5,3,6,4]
Output: 5
Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.
Example 2:

Input: prices = [7,6,4,3,1]
Output: 0
Explanation: In this case, no transactions are done and the max profit = 0.
 */
public class buySellStock {
    public static void main(String[] args) {
        int []prices = {7,1,5,3,6,4};
        int min=prices[0];
        int max =0;
        for(int i=1;i<prices.length;i++){


            int profit = prices[i]-min;
             max= Math.max(profit,max);
             min = Math.min(min,prices[i]);

        }
        System.out.println(max);
    }
}
