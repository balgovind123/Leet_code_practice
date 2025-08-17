package com.practice.javapractice._50_go_to_qns.arrays;

public class search_in_a_rotated_array {
    public static void main(String[] args) {
        int [] arr= {4,5,6,7,0,1,2,3};
        int k = 0;
        int index = find_in_rotated_arr(arr,k);
        System.out.println(index);
    }

    private static int find_in_rotated_arr(int[] arr, int k) {
        int low=0,high = arr.length-1;

        while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid]==k){
                return mid;

            }
            if(arr[low]<=arr[mid]){//left sorted
                if(arr[low]<=k && arr[mid]>=k){
                    high=mid-1;
                }else{
                    low=mid+1;
                }
            }else{//right sorted
                if(arr[mid]<=k && arr[high]>=k){
                    low=mid+1;
                }else{
                    high=mid-1;
                }
            }
        }
return -1;
    }
}
