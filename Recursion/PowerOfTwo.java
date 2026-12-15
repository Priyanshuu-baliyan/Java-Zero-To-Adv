package Recursion;

public class PowerOfTwo {
    public static void main(String[] args) {
        int n = 8;
        System.out.println(pow2(n));
    }
    public static boolean pow2(int n){
        if(n == 1) return true;
        else if(n < 1 || n % 2 != 0) return false;
        return pow2(n/2);
    }
    // revision
}