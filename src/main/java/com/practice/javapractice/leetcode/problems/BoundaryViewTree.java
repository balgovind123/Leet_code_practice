package com.practice.javapractice.leetcode.problems;

import java.util.ArrayList;
import java.util.List;

public class BoundaryViewTree {
    public static void main(String[] args) {

        TreeNodeBoundary treeNodeBoundary = new TreeNodeBoundary(1);
        treeNodeBoundary.left= new TreeNodeBoundary(2);
        treeNodeBoundary.right= new TreeNodeBoundary(3);
        treeNodeBoundary.right.left= new TreeNodeBoundary(4);
        treeNodeBoundary.right.right= new TreeNodeBoundary(5);

        List<Integer> list = new ArrayList<>();
        if(isLeaf(treeNodeBoundary)==false) list.add(treeNodeBoundary.val);
        getLeftView(treeNodeBoundary, list);
        getLeafNode(treeNodeBoundary, list);
        getRightView(treeNodeBoundary, list);

        System.out.println(list);
    }

    public static boolean isLeaf(TreeNodeBoundary root){
        return root.left==null && root.right==null;
    }

    private static void getLeafNode(TreeNodeBoundary root, List<Integer> list) {

       if(isLeaf(root)){
           list.add(root.val);
       }

        if(root.left!=null)getLeafNode(root.left, list);
        if(root.right!=null)getLeafNode(root.right,list);

    }

    private static void getLeftView(TreeNodeBoundary root, List<Integer> list) {
        TreeNodeBoundary cur = root.left;

        while (cur != null) {
            if (!isLeaf(cur)) {
                list.add(cur.val);
            }
                if (cur.left != null) {
                    cur = cur.left;
                } else {
                    cur = cur.right;
                }
        }
    }


    private static void getRightView(TreeNodeBoundary root, List<Integer> list) {
        int i=0;
        TreeNodeBoundary cur = root.right;
        while(cur !=null) {
            if (!isLeaf(cur)) {
                list.add(list.size() - i, cur.val);
                i++;
            }
            if(cur.right!=null){
                cur=cur.right;
            }else{
                cur=cur.left;
            }
        }
    }
}

class TreeNodeBoundary{
    int val;
    TreeNodeBoundary left,right;

    public TreeNodeBoundary(int val) {
        this.val = val;
    }

    public TreeNodeBoundary(int val, TreeNodeBoundary left, TreeNodeBoundary right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
