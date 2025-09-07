// two sum Better , hashmap
import java.util.HashMap;

public class Two_sum {
    public static int[] twosum(int[] arr, int target){
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int num=target-arr[i];
            if(map.containsKey(num)){
                return new int[]{map.get(num),i};
            }
            map.put(arr[i],i);
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args){
        int[] arr={2,6,5,8,11};
        int target=14;

        int[] result=twosum(arr, target);

        System.out.println(result[0]+" , "+result[1]);
    }
}
