package com.practice.javapractice._50_go_to_qns.arrays;

public class Min_INsortedArray {
    public static void main(String[] args) {
        int []arr = {3,4,5,1,2};//{4,5,6,7,0,1,2,3};

        System.out.println( minValueInSortedArray(arr));
        
    }

    private static int minValueInSortedArray(int[] arr) {

        int low=0, high = arr.length-1;
        int min = Integer.MAX_VALUE;
        while (low<=high){
            if(arr[low]<arr[high]){
                min=Math.min(arr[low],min);
                break;
            }

            int mid = (low+high)/2;

            if(arr[low]<arr[mid]){
                min = Math.min(min,arr[low]);
                low=mid+1;
            }else {
                min = Math.min(min,arr[mid]);
                high=mid-1;
            }
        }
        return min;
    }
}
