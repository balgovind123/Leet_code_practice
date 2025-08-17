package com.practice.javapractice._50_go_to_qns.linkedlist;
/*
Input: list1 = [1,2,4], list2 = [1,3,4]
Output: [1,1,2,3,4,4]
 */


class ListNode{
    int val;
    ListNode next;
    public ListNode(int val){
       this.val=val;
    }
    public ListNode(int val, ListNode next){
        this.val=val;
        this.next=next;
    }
}
public class merge_two_sorted_list {
    public static void main(String[] args) {
        
        ListNode root1 = new ListNode(1);
        root1.next=new ListNode(3);
        root1.next.next= new ListNode(5);
        //root1.next.next= new ListNode(5);


        ListNode root2 = new ListNode(2);
        root2.next=new ListNode(4);
        root2.next.next= new ListNode(6);

        ListNode res = mergeSort(root1,root2);
        while(res!=null){
            System.out.println(res.val);
            res=res.next;
        }

    }

    private static ListNode mergeSort(ListNode root1, ListNode root2) {
        if(root1 == null) return root2;
        if(root2 == null) return root1;
        ListNode res = root1;
        ListNode temp1 = null;



        while(root1!=null && root2!=null){
            ListNode temp = null;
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

    private static ListNode sort_two(ListNode root1, ListNode root2) {

        if(root1==null) return root2;
        if(root2==null) return root1;

        if(root1.val<root2.val){
            root1.next= sort_two(root1.next,root2);
            return root1;
        }else{
            root2.next= sort_two(root1,root2.next);
            return root2;
        }
    }
}
