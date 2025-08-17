package com.practice.javapractice.leetcode.company.Goldman;
/*
        String input = "aaabbbbcccccdd";
Maximum length: 5
Starting index: 7
Substring: ccccc
 */
public class largestcommonsubstring_index_length {
    public static void main(String[] args) {
        String input = "aaabbbbcccccdd";
        findLengthIndex(input);
    }

    private static void findLengthIndex(String input) {
        int startIndex=0;
        int maxstartIndex=0;
        int currentLength=0;
        int maxlength=0;
        for(int i=0;i<input.length()-1;i++){
            if(input.charAt(i)==input.charAt(i+1)){
                currentLength++;
            }else{
                if(currentLength>maxlength){
                    maxlength=currentLength;
                    maxstartIndex=startIndex;
                }
                startIndex=i;
                currentLength=1;
            }
        }
        System.out.println(maxlength+"--"+ (maxstartIndex+1));
    }
}
