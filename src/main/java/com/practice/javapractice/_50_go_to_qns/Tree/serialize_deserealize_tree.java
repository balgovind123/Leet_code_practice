package com.practice.javapractice._50_go_to_qns.Tree;

import java.util.LinkedList;
import java.util.Queue;

/*
Problem Statement: Given a Binary Tree, design an algorithm to serialise and deserialise it.
 There is no restriction on how the serialisation and deserialization takes place.
  But it needs to be ensured that the serialised binary tree can be deserialized to the original tree structure.
  Serialisation is the process of translating a data structure or object state into a format that can be stored or transmitted (for example, across a computer network) and reconstructed later.
 The opposite operation, that is, extracting a data structure from stored information, is deserialization.
 */
public class serialize_deserealize_tree {
    public static void main(String[] args) {
        sereal_desearTree root = new sereal_desearTree(1);
        root.left = new sereal_desearTree(2);
        root.right = new sereal_desearTree(3);
        root.right.left = new sereal_desearTree(4);
        root.right.right = new sereal_desearTree(5);
        inorder(root);
        do_serailization(root);
    }

    private static void do_serailization(sereal_desearTree root) {

        StringBuilder sb = new StringBuilder();
        Queue<sereal_desearTree> queue = new LinkedList<>();

        if(root==null){
            return;
        }
        queue.add(root);

        while (!queue.isEmpty()){
            
        }



    }

    private static void inorder(sereal_desearTree root) {
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.val);
        inorder(root.right);
    }

}

class sereal_desearTree{
    sereal_desearTree left, right;
    int val;
    sereal_desearTree(int val){
        this.val= val;
    }
}
