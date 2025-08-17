package com.practice.javapractice._50_go_to_qns.Tree;

public class MaximumDepth_of_tree {
    public static void main(String[] args) {
        MaxNodeEx root = new MaxNodeEx(12);
        root.left = new MaxNodeEx(8);
        root.right = new MaxNodeEx(18);
        root.left.left  = new MaxNodeEx(5);
        root.left.right = new MaxNodeEx(11);
        System.out.println(getHeight(root));
    }

    private static int getHeight(MaxNodeEx root) {
        if(root==null){
            return 0;
        }
        int lheight= getHeight(root.left);
        int rHeight = getHeight(root.right);
        return Math.max(lheight,rHeight)+1;

    }
}

class MaxNodeEx{
    MaxNodeEx left;
    MaxNodeEx right;
    int val;
    MaxNodeEx(int val){
        this.val=val;
    }
}