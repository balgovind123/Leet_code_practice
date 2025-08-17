//package com.practice.javapractice.leetcode.problems.Tree;
//
//import java.util.ArrayList;
//import java.util.LinkedList;
//import java.util.List;
//import java.util.Queue;
//
//public class RightViewTree {
//    public static void main(String[] args) {
//        TreeNode root = new TreeNode(1);
//        root.left = new TreeNode(2);
//        root.right = new TreeNode(3);
//        root.right.left = new TreeNode(4);
//        root.right.right = new TreeNode(5);
//
//        List<Integer> list = getRightView(root);
//        System.out.println(list);
//
//    }
//
//    private static List<Integer> getRightView(TreeNode root) {
//
//        List<Integer> list = new ArrayList<>();
//        Queue<TreeNode> queue = new LinkedList<>();
//        if (root ==null) return list;
//        queue.offer(root);
//
//        while(!queue.isEmpty()){
//            int level = queue.size();
//            for(int i=0;i<level;i++){
//                TreeNode cur = queue.poll();
//                if(i==level-1){
//                    //queue.offer(root);
//                    list.add(cur.val);
//                     if(cur.left!=null) queue.offer(cur.left);
//                    if(cur.right!=null) queue.offer(cur.right);
//                }
//
//            }
//        }
//        return list;
//    }
//}
//
//class TreeNode {
//    int val;
//    TreeNode left;
//    TreeNode right;
//    TreeNode() {
//    }
//
//    TreeNode(int val) {
//        this.val = val;
//    }
//    TreeNode(int val, TreeNode left, TreeNode right) {
//        this.val = val;
//        this.left = left;
//        this.right = right;
//    }
//}