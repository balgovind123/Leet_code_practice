package com.practice.javapractice.main;

import java.util.*;

//Input: l1 = [2,4,3], l2 = [5,6,4]Output: [7,0,8]Explanation: 342 + 465 = 807.
//Input: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]Output: [8,9,9,9,0,0,0,1]


public class Test5 {
    public static void main(String[] args) {
        //l1 = [2,4,3], l2 = [5,6,4]

        List l1 = Arrays.asList(9,9,9,9,9,9,9);
        List l2 = Arrays.asList(9,9,9,9);
        addList(l1,l2);
    }

    private static void addList(List<Integer> l1, List<Integer> l2) {

        Collections.reverse(l1);
        Collections.reverse(l2);
        List<Integer> res = new LinkedList<>();
        int carry =0;
        int n1 = l1.size()-1;
        int n2 = l2.size()-1;
        while(n1>=0 || n2>=0){

                int sum = l1.get(n1)+l2.get(n2);

                if(sum>=10){
                    int mod = sum%10;
                    res.add(mod);
                    carry=sum/10;//
                  //  sum+=carry;

                }else{
                    if(carry!=0){
                        sum+=carry;

                    }
                    res.add(sum);
                }
                n1--;
                n2--;
            }
        Collections.reverse(res);
        System.out.println(res);
    }
}
