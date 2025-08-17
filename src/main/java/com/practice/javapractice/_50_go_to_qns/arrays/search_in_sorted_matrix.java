package com.practice.javapractice._50_go_to_qns.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class search_in_sorted_matrix {
    public static void main(String[] args) {
        List<ArrayList<Integer>> list = new ArrayList<>();
        int target = 7;

        list.add(new ArrayList<>(Arrays.asList(1, 2, 3, 4)));
        list.add(new ArrayList<>(Arrays.asList(5, 6, 7, 8)));
        list.add(new ArrayList<>(Arrays.asList(9, 10, 11, 12)));
        System.out.println(find_element(list, target));
    }

    private static boolean find_element(List<ArrayList<Integer>> list, int target) {
        boolean flag = false;
        int row = list.size();
        int col = list.get(0).size();
        for (int i = 0; i < row; i++) {
            if (target >= list.get(i).get(0) && target <= list.get(i).get(col-1)) {
                flag = _binarySerach(target, list.get(i));
            }

        }
        return flag;
    }

    private static boolean _binarySerach(int target, ArrayList<Integer> list) {
        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (list.get(mid) == target) {
                return true;
            } else if (list.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }


        return false;
    }
}
