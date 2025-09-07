
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Threesum {
    public static List<Integer> threesum(int[] nums){
        Arrays.sort(nums);
        int n=nums.length;
        List<Integer> ans = new ArrayList<>();
        for(int i=0;i<n;i++){
            int j=i+1;
            int k=n-1;
            int sum=nums[i]+nums[j]+nums[k];
            if(sum<0){
                j++;
            }
            else if(sum>0){
                k--;
            }
            else{
                
                ans.addAll(Arrays.asList(nums[i], nums[j], nums[k]));
                j++;
                k--;
                while(j<k && nums[j]==nums[j-1]){
                    j++;
                }
                while(j<k && nums[k]==nums[k+1]){
                    k--;
                }
            }

        }
        return ans;
    }
    public static void main(String[] args){

    }
}
