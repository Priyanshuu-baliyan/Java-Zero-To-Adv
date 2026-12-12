package Recursion;

public class PrintNum1ToN {
    public static void main(String[] args) {
        print(1);
    }
    public static void print(int num){
        int n = 10;
        if(num > n){
            return;
        }
        System.out.println(num);
        print(++num);
    }
}
