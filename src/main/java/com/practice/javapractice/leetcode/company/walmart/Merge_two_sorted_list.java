package com.practice.javapractice.leetcode.company.walmart;



/*
You are given the heads of two sorted linked lists list1 and list2.

Merge the two lists into one sorted list. The list should be made by splicing together the nodes of the first two lists.

Return the head of the merged linked list.

Input: list1 = [1,2,4], list2 = [1,3,4]
Output: [1,1,2,3,4,4]
Example 2:

Input: list1 = [], list2 = []
Output: []
Example 3:

Input: list1 = [], list2 = [0]
Output: [0]
 */

class ListNode1{
    int val;
    ListNode1 next;
    public ListNode1(int val){
        this.val=val;
    }
    public ListNode1(int val, ListNode1 next){
        this.val=val;
        this.next=next;
    }
}

public class Merge_two_sorted_list {
    public static void main(String[] args) {

        ListNode1 root1 = new ListNode1(1);
        root1.next=new ListNode1(3);
        root1.next.next= new ListNode1(5);
        //root1.next.next= new ListNode(5);


        ListNode1 root2 = new ListNode1(2);
        root2.next=new ListNode1(4);
        root2.next.next= new ListNode1(6);

        ListNode1 res = mergeSort(root1,root2);
        while(res!=null){
            System.out.println(res.val);
            res=res.next;
        }

    }

    private static ListNode1 mergeSort(ListNode1 root1, ListNode1 root2) {
        if(root1 == null) return root2;
        if(root2 == null) return root1;
        ListNode1 res = root1;
        ListNode1 temp1 = null;



        while(root1!=null && root2!=null){
            ListNode1 temp = null;
            while(root1!=null && root1.val<root2.val){
                temp=root1;
                root1=root1.next;
            }

            temp.next=root2;
            //swape l1 and l2
            temp1=root1;
            root1=root2;
            root2=temp1;
        }
        return res;
    }
}
