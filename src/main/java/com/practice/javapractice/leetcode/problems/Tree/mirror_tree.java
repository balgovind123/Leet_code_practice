package com.practice.javapractice.leetcode.problems.Tree;

public class mirror_tree {
    public static void main(String[] args) {
        MirrorTreeNode root = new MirrorTreeNode(4);
        root.left = new MirrorTreeNode(2);
        root.left.left=new MirrorTreeNode(1);
        root.left.right=new MirrorTreeNode(3);
        root.right = new MirrorTreeNode(7);
        root.right.left = new MirrorTreeNode(6);
        root.right.right = new MirrorTreeNode(9);

        MirrorTreeNode res = invert(root);
    }

    private static MirrorTreeNode invert(MirrorTreeNode root) {
        if(root == null) return null;
        MirrorTreeNode temp = root;
        root.right= invert(root.left);
        root.left= invert(temp);
        return root;
    }

}

class MirrorTreeNode{
    int val;
    MirrorTreeNode left,right;
    MirrorTreeNode(int val){
        this.val=val;
    }
    MirrorTreeNode(int val,MirrorTreeNode left, MirrorTreeNode right){
        this.val=val;
        this.left=left;
        this.right=right;
    }


}
