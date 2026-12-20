package Searching_And_Sorting;
import java.util.*;

public  class InsertionSort {
    public static void main(String[] args) {
        int arr[] = {5, 4, 7, 3, 1, 2};
        System.out.println(Arrays.toString(insertionSort(arr)));

    }
    public static int[] insertionSort(int [] arr){
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int curr = arr[i];
            int prev = i-1;
            while(prev >= 0 && arr[prev] > curr){
                arr[prev + 1] = arr[prev];
                prev--;
            }
            arr[prev + 1] = curr;
        }
        return arr;
    }
}