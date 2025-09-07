class Solution {
    public static int lowerbound(int[] nums, int x){
        int low=0;
        int high=nums.length-1;
        int ans=nums.length;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]>=x){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    public static int upperbound(int[] nums, int x){
        int low=0;
        int high=nums.length-1;
        int ans=nums.length;
        while(low<=high){
            int mid=(low+high)/2;
            
            if(nums[mid]>x){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int lb=lowerbound(nums,target);
        int ub=upperbound(nums, target);
        if(lb==nums.length || nums[lb]!=target){
            return new int[] {-1,-1};
        }
        return new int[] {lb, ub -1};
    }
}