package com.practice.javapractice._50_go_to_qns.Tree;

public class Two_tree_identical {

    public static void main(String[] args) {
        TwoTreeIdentical root = new TwoTreeIdentical(1);
        TwoTreeIdentical root1 = new TwoTreeIdentical(1);
        root1.left = new TwoTreeIdentical(2);
        root1.right = new TwoTreeIdentical(3);
        root1.left.left = new TwoTreeIdentical(4);

        // Node2
        TwoTreeIdentical root2 = new TwoTreeIdentical(1);
        root2.left = new TwoTreeIdentical(2);
        root2.right = new TwoTreeIdentical(3);
        root2.left.left = new TwoTreeIdentical(4);

        System.out.println(checkIdentiacl(root1, root2));
    }

    private static boolean checkIdentiacl(TwoTreeIdentical node1, TwoTreeIdentical node2) {


        // If both nodes are NULL,
        // they are identical
        if (node1 == null && node2 == null) {
            return true;
        }
        // If only one of the nodes is
        // NULL, they are not identical
        if (node1 == null || node2 == null) {
            return false;
        }
        // Check if the current nodes
        // have the same data value
        // and recursively check their
        // left and right subtrees
        return ((node1.val == node2.val)
                && checkIdentiacl(node1.left, node2.left)
                && checkIdentiacl(node1.right, node2.right));
    }
}

 class TwoTreeIdentical{
    int val;
    TwoTreeIdentical left;
    TwoTreeIdentical right;

    TwoTreeIdentical(int val){
        this.val = val;
    }
}
