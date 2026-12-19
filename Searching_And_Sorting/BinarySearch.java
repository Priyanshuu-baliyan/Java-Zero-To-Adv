package Searching_And_Sorting;

public class BinarySearch {
    public static void main(String[] args) {
        int arr[] = {2, 5, 7, 11, 19, 21};
        int target = 5;
        System.out.println(binarySearch(arr, target));
    }
    public static int binarySearch(int [] arr, int target){
        int left = 0;
        int right = arr.length - 1;

        while(right >= left){
            int mid = left + (right - left) / 2;
            if(arr[mid] == target){
                return mid;
            } else if( target > arr[mid]){
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return - 1; 
    }
}
