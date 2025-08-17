package com.practice.javapractice.leetcode.company;

import java.util.Arrays;

public class MicroSoft {
    public static void main(String[] args) {
        int T[]={3,2,1};
        System.out.println(timeCal(T));
    }

    private static int timeCal(int[] t) {
        Arrays.sort(t);
        long totalWaitingTime =0;
        long cumTime =0;
        int MOD = 1_000_000_000;
        for(int time:t){
            cumTime+=time;
            totalWaitingTime+=cumTime;
            totalWaitingTime%=MOD;
//            if(totalWaitingTime>=MOD){
//                totalWaitingTime%=MOD;
//            }
        }
        return (int)(totalWaitingTime%MOD);
    }
}
