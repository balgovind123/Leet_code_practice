package com.practice.javapractice._50_go_to_qns.Tree;
/*
 Given a Binary Tree, determine the maximum sum achievable along any path within the tree. A path in a binary tree is defined as a sequence of nodes where each pair of adjacent nodes is connected by an edge. Nodes can only appear once in the sequence, and the path is not required to start from the root. Identify and compute the maximum sum possible along any path within the given binary tree.

Examples
Example 1:
				Input:Binary Tree: -10 9 20 -1 -1 15 7
				Output: 42
				Explanation: Out of all the paths possible in the Binary Tree, 15 -> 20 -> 7 has the greatest sum ie. 42.
 */
public class Maximum_Sum_Path_in_Binary_Tree {
    public static void main(String[] args) {
        MaximumSumPath root = new MaximumSumPath(1);
        root.left = new MaximumSumPath(2);
        root.right = new MaximumSumPath(3);
        root.left.left = new MaximumSumPath(4);
        root.left.right = new MaximumSumPath(5);
        root.left.right.right = new MaximumSumPath(6);
        root.left.right.right.right = new MaximumSumPath(7);
        int max[] = {Integer.MIN_VALUE};
        System.out.println(getMaximumSum(root,max));
    }

    private static int getMaximumSum( MaximumSumPath root, int[] max) {

        if(root==null) return 0;
        int leftSum = Math.max(0,getMaximumSum(root.left,max));
        int rightSum = Math.max(0,getMaximumSum(root.right,max));
        max[0] = Math.max(max[0],root.val+leftSum+rightSum);
        return Math.max(leftSum,rightSum)+root.val;
    }
}


class MaximumSumPath{
    MaximumSumPath left,right;
    int val;
    MaximumSumPath(int val){
        this.val= val;
    }

}