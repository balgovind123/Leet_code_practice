package com.practice.javapractice.leetcode.company.jpmorgan;

import java.util.ArrayList;
import java.util.List;

class TreeNodeRight {
    int val;
    TreeNodeRight left;
    TreeNodeRight right;
    TreeNodeRight() {
    }
    TreeNodeRight(int val) {
        this.val = val;
    }
    TreeNodeRight(int val, TreeNodeRight left, TreeNodeRight right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
public class RightViewTreeBinary {
    public static void main(String[] args) {
        TreeNodeRight root = new TreeNodeRight(1);
        root.left = new TreeNodeRight(2);
        root.right = new TreeNodeRight(3);
        root.right.left = new TreeNodeRight(4);
        root.right.right = new TreeNodeRight(5);
        int level =0;
        List<Integer> nodes = new ArrayList<>();
        List<Integer> list = getTreeRightView(root, level, nodes);
        System.out.println(list);
    }

    private static List<Integer> getTreeRightView(TreeNodeRight root, int level, List nodes) {

        if(root==null) return nodes;
        if(level==nodes.size()){
            nodes.add(root.val);
        }

        getTreeRightView(root.right,level+1,nodes);
        getTreeRightView(root.left,level+1,nodes);


        return nodes;
    }
}
