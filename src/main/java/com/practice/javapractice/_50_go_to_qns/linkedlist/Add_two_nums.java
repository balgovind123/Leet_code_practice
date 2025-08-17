package com.practice.javapractice._50_go_to_qns.linkedlist;

class ListNum{

    int val;

    ListNum next;

    ListNum(int val){
        this.val=val;
    }

}
public class Add_two_nums {
    public static void main(String[] args) {
        ListNum root = new ListNum(3);
        root.next = new ListNum(4);
        root.next.next = new ListNum(2);

//743
//564
        ListNum root2 = new ListNum(4);
        root2.next = new ListNum(6);
        root2.next.next = new ListNum( 5);
        ListNum lisnum = two_sum(root,root2);
        while(lisnum!=null){
            System.out.println(lisnum.val);
            lisnum=lisnum.next;

        }
    }

    private static ListNum two_sum(ListNum root, ListNum root2) {

        ListNum ans = new ListNum(0);
        ListNum temp=ans;
        int carry=0;
        while(root!=null || root2!=null){
            int sum =0;
            if(root!=null){
                sum+=root.val;
                root=root.next;
            }
            if(root2!=null){
                sum+=root2.val;
                root2=root2.next;
            }
            sum+=carry;
            carry= sum/10;
            sum = sum%10;
            temp.next= new ListNum(sum);
            temp=temp.next;

        }
        return ans.next;
    }
}
