//package com.practice.javapractice.leetcode.repeatpractice;
//
//
///**
// * doubly linked list
// * next node:-pointing to next
// * prev node:- can point to any node
// *  op:-
// *  return deep copy of this doubly linked list
// *
// *
// *  1<->2<->3
// *  cur=1
// *
// *
// *
// *
// *
// */
//
//
//
//public class Test3 {
//
//    public static Node deep(Node root) {
//        if (root ==null){
//            return root;
//        }
//        Node deepCopy=;//should be deep copy of root
//        Node curr= root;
//
//      while(curr.next!=null){
//          Node newnode = new Node(curr.value);
//          deepCopy = newNode;
//          deepCopy.next= cur.next;
//          deepCopy.prev = curr.prev;
//          curr= curr.next;
//      }
//
//        return deepCopy;
//
//
//    }
//}
