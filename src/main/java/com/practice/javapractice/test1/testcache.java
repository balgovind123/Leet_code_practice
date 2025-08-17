package com.practice.javapractice.test1;


import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

class Node{

     int key;
     int value;

    Node next;
    Node prev;

    Node(int key, int value){
    this.key=key;
    this.value=value;
    }
}

class LRU{
    int capacity;
    Map<Integer,Node> map;

    Node head;
    Node tail;
    LRU(int capacity){
        this.capacity=capacity;
        map = new LinkedHashMap<>();
        head = new Node(-1,-1);
        tail = new Node(-1,-1);
        head.next=tail;
        tail.prev=head;
    }

    int get(int key){

        if(!map.containsKey(key)) return -1;

        Node res = map.get(key);
        remove(res);
        add(res);
        return res.value;
    }

    void remove(Node node){
        node.next.prev=node.prev;
        node.prev.next=node.next;
    }

    void add(Node node){

        Node preE = node.prev;
        preE.next = node;
        node.next = head;
        node.prev= tail;
    }

    void put(int key, int value){

        if(map.size()>capacity){
            Node del = map.get(key);
            remove(del);
        }


        if(map.containsKey(key)){
            Node delNode = map.get(key);
            remove(delNode);
            Node newNode = new Node(key,value);
            add(newNode);
            map.put(key,newNode);
        }







    }


}











public class testcache {
}
