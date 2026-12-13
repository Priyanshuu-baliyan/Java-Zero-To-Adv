package Recursion;

public class FindMax {
    public static void main(String[] args) {
        // int [] arr = {5, 4, 2, 1, 0, 3, 20};
        int [] arr = {-5, -4, -2, -3, -20};
        int n = arr.length - 1;
        System.out.println(findMax(n, arr));
    }
    public static int findMax(int n, int[] arr){
        if(n == 0) return arr[0];
        // if(arr[n] > findMax(n-1, arr)){
        //     return arr[n];
        // } else {
        //     return findMax(n-1, arr);
        // }

        int maxOfRest = findMax(n-1, arr);
        if(arr[n] > maxOfRest){
            return arr[n];
        } else {
            return maxOfRest;
        }
    } 
}
