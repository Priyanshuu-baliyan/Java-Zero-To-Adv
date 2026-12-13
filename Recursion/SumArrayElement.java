package Recursion;

public class SumArrayElement {
    public static void main(String[] args) {
        int [] arr = {5, 4, 2, 1, 0, 3};
        int n = arr.length - 1;
        System.out.println(sumArr(n, arr));
    }

    public static int sumArr(int n, int [] arr){
        if(n == 0) return arr[0];
        return arr[n] + sumArr(n-1, arr);
    }
    
}
