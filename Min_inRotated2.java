public class Min_inRotated2 {
    public static int mini(int[] nums){
        int ans=Integer.MAX_VALUE;
        int low=0;
        int high=nums.length-1;
        while(nums[low]<=nums[high]){
            int mid=(low+high)/2;
            ans=Math.min(ans, nums[mid]);
            if(nums[low]==nums[mid] && nums[mid]==nums[high]){
                low++;
                high--;
                continue;
            }
            if(nums[low]<=nums[mid]){
                ans=Math.min(ans, nums[low]);
                low=mid+1;
            }
            else{
                high=mid-1;
                ans=Math.min(ans, nums[mid]);
            }
        }
        return ans;
    }
}
