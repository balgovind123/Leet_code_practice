package com.practice.javapractice._50_go_to_qns.Tree;

import java.util.*;

public class topView {

    public static void main(String[] args) {
        NodeTop root = new NodeTop(1);
        root.left = new NodeTop(2);
        root.left.left = new NodeTop(4);
        root.left.right = new NodeTop(10);
        root.left.left.right = new NodeTop(5);
        root.left.left.right.right = new NodeTop(6);
        root.right = new NodeTop(3);
        root.right.right = new NodeTop(10);
        root.right.left = new NodeTop(9);
        List<Integer> res= topViewFunc(root);
        System.out.println(res);
    }

    private static List<Integer> topViewFunc(NodeTop root) {

//
//        List<Integer> ans = new ArrayList<>();
//        if (root == null) {
//            return ans;
//        }
//        Queue<Pair<NodeTop, Integer>> queue = new LinkedList<>();
//        Map<Integer,Integer> map = new TreeMap<>();
//        queue.add(new Pair<>(root,0));
//
//        while(!queue.isEmpty()){
//            Pair<NodeTop, Integer> p = queue.poll();
//            NodeTop node = p.getKey();
//            int val = p.getValue();
//            if (!map.containsKey(val)){
//                    map.put(val,node.val);
//
//            }
//
//            if(root.left!=null){
//                queue.add(new Pair<>(node.left, val-1));
//            }
//
//            if(root.right!=null){
//                queue.add(new Pair<>(node.right, val+1));
//            }
//        }
//        for(Map.Entry<Integer,Integer> m:map.entrySet()){
//            //System.out.println(m.getValue());
//            ans.add(m.getValue());
//
//        }
//        //System.out.println(ans);
//        return ans;
        // List to store the result
        List<Integer> ans = new ArrayList<>();

        // Check if the tree is empty
        if (root == null) {
            return ans;
        }

        // Map to store the top view nodes
        // based on their vertical positions
        Map<Integer, Integer> mpp = new TreeMap<>();

        // Queue for BFS traversal, each element
        // is a pair containing node
        // and its vertical position
        Queue<Pair<NodeTop, Integer>> q = new LinkedList<>();

        // Push the root node with its vertical
        // position (0) into the queue
        q.add(new Pair<>(root, 0));

        // BFS traversal
        while (!q.isEmpty()) {
            // Retrieve the node and its vertical
            // position from the front of the queue
            Pair<NodeTop, Integer> pair = q.poll();
            NodeTop node = pair.getKey();
            int line = pair.getValue();

            // If the vertical position is not already
            // in the map, add the node's data to the map
            if (!mpp.containsKey(line)) {
                mpp.put(line, node.val);
            }

            // Process left child
            if (node.left != null) {
                // Push the left child with a decreased
                // vertical position into the queue
                q.add(new Pair<>(node.left, line - 1));
            }

            // Process right child
            if (node.right != null) {
                // Push the right child with an increased
                // vertical position into the queue
                q.add(new Pair<>(node.right, line + 1));
            }
        }

        // Transfer values from the
        // map to the result list
        for (int value : mpp.values()) {
            ans.add(value);
        }

        return ans;
    }
}

class NodeTop{
    int val;
    NodeTop left;
    NodeTop right;
    NodeTop(int val){
        this.val=val;
        left = null;
        right=null;
    }

    public int getVal() {
        return val;
    }

    public void setVal(int val) {
        this.val = val;
    }

    public NodeTop getLeft() {
        return left;
    }

    public void setLeft(NodeTop left) {
        this.left = left;
    }

    public NodeTop getRight() {
        return right;
    }

    public void setRight(NodeTop right) {
        this.right = right;
    }
}
