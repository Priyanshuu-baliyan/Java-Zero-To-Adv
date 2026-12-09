package Arrays.Exercise;
import java.util.Arrays;
public class mergeSortedArray{
    public static void main(String[] args) {
        int[] num1 = {1, 2, 3, 0, 0, 0};
        int [] num2 = {2, 5, 6};

        int m = 3;
        int n = 3;

        mergeSortArr(num1, m, num2, n);
        System.out.println(Arrays.toString(num1));
    }

    public static void mergeSortArr(int[]num1, int m, int [] num2, int n){
        int p1 = m-1;
        int p2 = n-1;
        int i = m+n - 1;
        while(p2 >= 0){
            if(p1 >= 0 && num1[p1] > num2[p2]){
                num1[i] = num1[p1];
                i--;
                p1--;
            } else {
                num1[i] = num2[p2];
                i--;
                p2--;
            }
        }
    }
    // revision 

}