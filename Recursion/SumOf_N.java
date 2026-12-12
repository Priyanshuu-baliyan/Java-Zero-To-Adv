package Recursion;

public class SumOf_N {
    public static void main(String[] args) {
        int n = 10;
        System.out.println("Sum of First N number is : " + sumOfNumber(n));
    }
    public static int sumOfNumber(int n) {
        if(n == 0) return 0;
        return n + sumOfNumber(n-1);
    }
}
