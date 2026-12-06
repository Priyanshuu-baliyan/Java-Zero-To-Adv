package Arrays.Exercise;

public class MaximumConsecutive1 {
    public static void main(String[] args) {
        int num [] = {1, 1, 0, 0, 1, 1, 1};
        System.out.println("max consecutive 1 is: " + conseBin(num));
    }

    public static int conseBin(int [] num){
        int n = num.length;
        int count = 0;
        int maxCount = 0;
        for(int i = 0; i < n; i++){
            if(num[i] == 1){
                count++;
            } else {
              maxCount =  Math.max(maxCount, count);
              count = 0;
            }
        }
        return Math.max(maxCount, count);
    }
}
