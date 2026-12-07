package Arrays.Exercise;

class MissingNumber {
    public static void main(String[] args) {
        int nums[] = {0, 1, 2, 4};
        System.out.println(missingNum(nums));
    }

    public static int missingNum(int nums[]){
        int n = nums.length;
        int totalSum = n * (n + 1) / 2;
        int partialSum = 0;
        for(int i = 0; i < n; i++){
            partialSum += nums[i];
        }
        return totalSum - partialSum;
    }
    
}