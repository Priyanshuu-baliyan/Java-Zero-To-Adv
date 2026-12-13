package Recursion;

public class SumOdd {
    public static void main(String[] args) {
        int arr[] = {5, 3, 2, 0, 1, 4};
        int n = arr.length - 1;
        System.out.println(sumOddEle(n, arr));
    }
    public static int sumOddEle(int n, int [] arr){
        boolean isOdd = arr[n] % 2 != 0;
        if(n == 0){
            return isOdd ? arr[n] : 0;
        } else{
            return (isOdd ? arr[n] : 0) + sumOddEle(n-1, arr);
        }
    }
}
