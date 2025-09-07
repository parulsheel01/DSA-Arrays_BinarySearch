
import java.util.HashMap;

public class CntSubarrayXor {
    public static int cntsubarray(int[] nums, int k){
        int cnt=0;
        int xr=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num : nums){
            xr=xr^num;
            if(xr==k){
                cnt++;
            }
            int x=xr^k;
            if(map.containsKey(x)){
                cnt=cnt+map.get(x);
            }
            map.put(xr, map.getOrDefault(xr,0)+1);

        }
        return cnt;
    }
    public static void main(String[] args){
        int[] arr = {4, 2, 2, 6, 4};
        int k = 6;

        int result = cntsubarray(arr, k);
        System.out.println("Number of subarrays with XOR = " + k + " is: " + result);
    }
}
