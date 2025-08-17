package com.practice.javapractice._50_go_to_qns.linkedlist;


import java.util.ArrayList;
import java.util.List;

class Lis{
    int val;
    Lis next;
    Lis(int val){
        this.val=val;

    }
}
public class merged_k_sorted_list {
    public static void main(String[] args) {
        Lis root1 = new Lis(1);
        root1.next = new Lis(5);
        root1.next.next = new Lis(9);

        Lis root2 = new Lis(2);
        root2.next = new Lis(7);
        root2.next.next = new Lis(11);


        Lis root3 = new Lis(4);
        root3.next = new Lis(6);
        root3.next.next = new Lis(10);

        List<Lis> mul = new ArrayList<>();
        mul.add(root1);
        mul.add(root2);
        mul.add(root3);

        Lis re = merge_k_sorted(mul);

        while(re!=null){
            System.out.println(re.val);
            re=re.next;
        }

    }

    private static Lis  merge_k_sorted(List<Lis> mul) {

        Lis res = null;
        int n = mul.size();
        for(int i=0;i<n;i++){
        res = mer(res,mul.get(i));
        }
        return res;
    }


    private static Lis mer(Lis l1, Lis l2){

        /*
        with recurresion

        if(l1==null) return l2;
        else if(l2==null) return l1;
        else if (l1.val<l2.val){
            l1.next = mer(l1.next,l2);
            return l1;
        }else{
            l2.next = mer(l1,l2.next);
            return l2;
        }*/
        Lis res = l1;
        if(l1==null) return l2;
        if(l2==null) return l1;
        Lis temp1 = null;
        while(l1!=null && l2!=null ){

            Lis temp = null;
            while(l1!=null && l1.val<l2.val){
                temp = l1;
                l1=l1.next;
            }

            temp.next =l2;
            temp1=l1;
            l1=l2;
            l2=temp1;

        }
return res;


    }
}
