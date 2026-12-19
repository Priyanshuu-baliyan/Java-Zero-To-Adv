package Searching_And_Sorting;

public class LinearSearch {
    public static void main(String[] args) {
        int [] arr = {5, 2, 7, 8, 9, 1};
        int target = 7;
        System.out.println(linerSearch(arr, target));
    }
    public static int linerSearch(int [] arr, int target){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }
}