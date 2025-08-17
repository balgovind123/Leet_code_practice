package com.practice.javapractice._50_go_to_qns.matrix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Spiral_matrix {
    public static void main(String[] args) {
        //Matrix initialization.
        int[][] mat = {{1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}};

        print_spiral(mat);
    }

    private static void print_spiral(int[][] mat) {
        List<Integer> ans = new ArrayList<>();
        int col= mat[0].length;
        int row = mat.length;
        int left=0,right=col-1,top=0,bottom=row-1;
        while(top<=bottom && left<=right){

            for(int i=left;i<=right;i++){
                ans.add(mat[top][i]);
            }
            top++;
            for(int i=top;i<=bottom;i++){
                ans.add(mat[i][right]);
            }
            right--;
            for(int i=right;i>=left;i--){
                ans.add(mat[bottom][i]);
            }
            bottom--;
            for(int i=bottom;i>=top;i--)
            {
                ans.add(mat[i][left]);
            }
            left++;

        }
        System.out.println(ans);

    }
}
