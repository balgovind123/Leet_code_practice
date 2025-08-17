package com.practice.javapractice._50_go_to_qns.Tree;



import java.util.*;

public class BottomView {
    public static void main(String[] args) {

        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(10);
        root.left.left.right = new Node(5);
        root.left.left.right.right = new Node(6);
        root.right = new Node(3);
        root.right.right = new Node(10);
        root.right.left = new Node(9);

        bottonViewFunc(root);

    }

    private static void bottonViewFunc(Node root) {


        List<Integer> ans = new ArrayList<>();
        Queue<Pair<Integer, Node>> queue = new LinkedList<>();
        Map<Integer,Integer> map = new TreeMap<>();

        queue.add(new Pair<>(0,root));

        while(!queue.isEmpty()){

            Pair<Integer,Node> p = queue.poll();
            Node node = p.getValue();
            int val = p.getKey();
            map.put(val, node.val)    ;

            if(node.left!=null){
                //map.put( node.val, val+1)    ;
                queue.add(new Pair<>(val-1,node.left));

            }

            if(node.right!=null){
                queue.add(new Pair<>(val+1,node.right));
            }

        }
        // Transfer values from the
        // map to the result list
        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            ans.add(entry.getValue());
        }
        System.out.println(ans);

    }
}

class Node{
    int val;
    Node left;
    Node right;
//    Node(int val, Node left, Node right){
//        this.val=val;
//        this.left=left;
//        this.right=right;
//    }
    Node(int val){
        this.val=val;
    }

    public int getVal() {
        return val;
    }

    public void setVal(int val) {
        this.val = val;
    }

    public Node getLeft() {
        return left;
    }

    public void setLeft(Node left) {
        this.left = left;
    }

    public Node getRight() {
        return right;
    }

    public void setRight(Node right) {
        this.right = right;
    }
}

class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() { return key; }
    public V getValue() { return value; }
}