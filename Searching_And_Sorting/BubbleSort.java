package Searching_And_Sorting;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int [] arr = {1, 2, 4, 11, 9};
        // System.out.println(bubbleSort(arr)); it's print hashcode
        System.out.println(Arrays.toString(bubbleSort(arr))); 
    }
    public static int[] bubbleSort(int [] arr){
        int n = arr.length;
        for(int i = 0; i < n - 1; i++){
            boolean isSwapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if(arr[j] > arr[j+1]){
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                    isSwapped = true;
                }
            }
            if(!isSwapped) break;
        }
        return arr;
    }
}
