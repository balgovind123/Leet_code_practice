package com.practice.javapractice._50_go_to_qns.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Problem Statement: Given an array, print all the elements which are leaders. A Leader is an element that is greater than all of the elements on its right side in the array.
 */
public class leadersinarray {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(10, 22, 12, 3, 0, 6));
        find_Leader(list);
    }
    private static void find_Leader(List<Integer> list) {
        List<Integer> ans = new ArrayList<>();
        int n = list.size();
        int max = list.get(n-1);
        ans.add(max);
        for(int i=n-2;i>=0;i--){
            if(max<list.get(i)){
                ans.add(list.get(i));
                max = list.get(i);

            }
        }
        System.out.println(ans);

    }
//    private static void find_Leader(List<Integer> list) {
//        List<Integer> ans = new ArrayList<>();
//
//        for (int i = 0; i < list.size(); i++) {
//            int ele = list.get(i);
//            boolean flag = true;
//            for (int j = i; j < list.size(); j++) {
//                if (ele < list.get(j)) {
//                    flag = false;
//                    break;
//                }
//            }
//            if (flag) {
//                ans.add(ele);
//            }
//        }
//        System.out.println(ans);
//    }
}
