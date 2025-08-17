package com.practice.javapractice._50_go_to_qns.arrays;

/*


arr = [1,3,4,5,2,3,3,9,1,3]
move all 3 towards end
[1,4,5,2,9,1,3,3,3,3]
 */
public class keep_3_to_rightMost {
    public static void main(String[] args) {
        int arr[] =  {1,3,4,5,2,3,3,9,1,3};
        int left=0;
        int j=arr.length-1;
        // 1,3,4,5,2
        for (int right = 0; right < arr.length; right++) {
            if (arr[right] != 3) {
                arr[left++] = arr[right];
            }
        }

        // Fill the remaining positions with 3s
        while (left < arr.length) {
            arr[left++] = 3;
        }

        for(int k=0;k<arr.length;k++){
            System.out.print(arr[k]);
        }


    }


}
