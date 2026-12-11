package Recursion;

public class PrintNum {
    public static void main(String[] args) {
        int n = 5;
        printNum(n);;
    }
    public static void printNum(int n){
        if (n == 0) {  // Base Condition
            return;
        }
        System.out.println(n);;
        n -= 1;
        printNum(n); // Recursive Case
    }
}
