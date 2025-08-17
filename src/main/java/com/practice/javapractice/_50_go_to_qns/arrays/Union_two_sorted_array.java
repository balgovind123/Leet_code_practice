package com.practice.javapractice._50_go_to_qns.arrays;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Union_two_sorted_array {
    public static void main(String[] args) {
        int n = 10, m = 7;
        int arr1[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int arr2[] = {2, 3, 4, 4, 5, 11, 12};
        union_arr(arr1,arr2,n,m);
    }

    //this is using two pointers
    private static void union_arr(int[] arr1, int[] arr2, int n, int m) {
        List<Integer> list = new ArrayList<>();
        int i = 0, j = 0; // pointers
        ArrayList<Integer > Union=new ArrayList<>(); // Uninon vector
        while (i < n && j < m) {
            if (arr1[i] <= arr2[j]) // Case 1 and 2
            {
                if (Union.size() == 0 || Union.get(Union.size()-1) != arr1[i])
                    Union.add(arr1[i]);
                i++;
            } else // case 3
            {
                if (Union.size() == 0 || Union.get(Union.size()-1) != arr2[j])
                    Union.add(arr2[j]);
                j++;
            }
        }
        while (i < n) // IF any element left in arr1
        {
            if (Union.get(Union.size()-1) != arr1[i])
                Union.add(arr1[i]);
            i++;
        }
        while (j < m) // If any elements left in arr2
        {
            if (Union.get(Union.size()-1) != arr2[j])
                Union.add(arr2[j]);
            j++;
        }
        System.out.println(Union);

        }



//    private static void union_arr(int[] arr1, int[] arr2, int n, int m) {
//        List<Integer> list = new ArrayList<>();
//        Set<Integer> set = new HashSet<>();
//        for(int i=0;i<n;i++){
//            set.add(arr1[i]);
//        }
//        for(int i=0;i<m;i++){
//            set.add(arr2[i]);
//        }
//
//        for(Integer i: set){
//            list.add(i);
//        }
//        System.out.println(list);
//    }
}
