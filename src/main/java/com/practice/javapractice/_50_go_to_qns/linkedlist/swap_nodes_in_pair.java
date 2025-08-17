package com.practice.javapractice._50_go_to_qns.linkedlist;

class ListS{
    int val;
    ListS next;
    ListS(int val){
        this.val=val;
    }

}
public class swap_nodes_in_pair {

    public static void main(String[] args) {
        ListS root1 = new ListS(1);
        root1.next = new ListS(2);
        root1.next.next = new ListS(3);
        root1.next.next.next = new ListS(4);
        ListS re = swap_inpairs(root1);
        while (re!=null){

            System.out.println(re.val);
            re = re.next;
        }
    }

    private static ListS swap_inpairs(ListS root1) {

    if(root1==null) return root1;

        ListS firstNode = root1;
        ListS second = root1.next;
        //swap
        firstNode.next = swap_inpairs(second.next);
        second.next= firstNode;
        return second;
        }


}
