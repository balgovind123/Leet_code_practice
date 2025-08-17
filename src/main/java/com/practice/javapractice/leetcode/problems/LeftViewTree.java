package com.practice.javapractice.leetcode.problems;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LeftViewTree {
    public static void main(String[] args) {
        TreeNodeLeft root = new TreeNodeLeft(1);
        root.left = new TreeNodeLeft(2);
        root.right = new TreeNodeLeft(3);
        root.right.left = new TreeNodeLeft(4);
        root.right.right = new TreeNodeLeft(5);

        System.out.println(getLeftView(root));
    }

    private static List<Integer> getLeftView(TreeNodeLeft root) {

        Queue<TreeNodeLeft> queue = new LinkedList<>();
        List<Integer> list = new ArrayList<>();
        if(root==null) return list;
        queue.offer(root);
        while(!queue.isEmpty()){
            int level = queue.size();
            for(int i=0;i<level;i++){
                TreeNodeLeft cur = queue.poll();
                if (i==level-1){
                    list.add(cur.val);
                }
                if(cur.right!=null){
                    queue.offer(cur.right);
                }

                if(cur.left!=null){
                    queue.offer(cur.left);
                }
            }
        }
        return list;
    }
}

class TreeNodeLeft{
    int val;
    TreeNodeLeft left,right;

    public TreeNodeLeft(int val) {
        this.val = val;
    }

    public TreeNodeLeft(int val, TreeNodeLeft left, TreeNodeLeft right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
