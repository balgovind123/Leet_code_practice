package com.practice.javapractice.leetcode.company.walmart;

//  Definition for singly-linked list.
class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

public class add_two_linkedList_nodes {
    public static void main(String[] args) {

        // Create first number: 243 (3 -> 4 -> 2)
        ListNode l1 = new ListNode(3, new ListNode(4, new ListNode(2)));




        // Create second number: 564 (4 -> 6 -> 5)
        ListNode l2 = new ListNode(4, new ListNode(6, new ListNode(5)));
        ListNode vl11 = addTwoNumbers(l1,l2);
        while(vl11!=null){

                System.out.println(vl11.val);


            vl11=vl11.next;
        }


    }

    private static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int  carry=0;
        ListNode ans = new ListNode(0);
        ListNode temp = ans;
        while(l1!=null || l2!=null || carry==1){
            int sum=0;
            if(l1!=null){
                sum+=l1.val;
                l1=l1.next;
            }
            if(l2!=null){
                sum+=l2.val;
                l2=l2.next;
            }

            sum+=carry;
            carry=sum/10;
            sum=sum%10;
            temp.next = new ListNode(sum);
            temp=temp.next;

        }
return ans.next;

    }
}
