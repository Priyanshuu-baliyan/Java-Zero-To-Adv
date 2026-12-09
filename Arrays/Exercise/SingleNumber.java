package Arrays.Exercise;

// import java.util.HashMap;

public class SingleNumber {
    public static void main(String[] args) {
        int nums[] = {1, 2, 4, 3, 4, 2, 1};
        System.out.println(singleNum(nums));
    }

    // public static int singleNum(int [] nums){
    //     HashMap<Integer, Integer> mp = new HashMap<>();
    //     for(int n : nums){
    //         mp.put(n,mp.getOrDefault(n, 0) + 1);
    //     }

    //     for(int n : nums){
    //         if(mp.get(n) == 1){
    //             return n;
    //         }
    //     }
    //     return -1;
    // }

    public static int singleNum(int [] nums){
        int xor = 0;
        for(int n : nums){
            // a (xor) a = 0,
            // a (xor) 0 = a, 
            xor = xor ^ n; 
            
        }
        return xor;
    }
}
