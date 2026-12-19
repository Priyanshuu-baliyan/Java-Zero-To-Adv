package Searching_And_Sorting;
import java.util.*;

public class SelectionSort {
    public static void main(String[] args) {
        int [] arr = {10, 5, 3, 1, 7, 2};
        System.out.println(Arrays.toString(selectionSort(arr)));
    }
    public static int[] selectionSort(int [] arr){
        int n = arr.length;
        for(int i = 0; i < n - 1; i++){
            int min = i;
            for(int j = i + 1; j < n; j++){
                if(arr[j] < arr[min]){
                    min = j;
                }
            }
            if(min != i){
                int temp = arr[i];
                arr[i] = arr[min];
                arr[min] = temp;
            }
        }
        return arr;
    }
}
