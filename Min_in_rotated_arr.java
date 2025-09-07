public class Min_in_rotated_arr{
    public static int mini(int[] nums){
        int ans=Integer.MAX_VALUE;
        int low=0;
        int high=nums.length-1;
        
        while(low<=high){
            int mid=(low+high)/2;
            ans=Math.min(nums[mid],ans);
            if(nums[low]<=nums[high]){
                ans=Math.min(ans, nums[low]);
                break;
            }
            if(nums[low]<=nums[mid]){
                ans=Math.min(ans, nums[low]);
                low=mid+1;
            }
            else{
                high=mid-1;
                //ans=Math.min(nums[mid],ans); also can be here
            }
        }
        return ans;
    }
    public static void main(String[] args){
        int[] arr={4,5,6,7,0,1,2};
        int answer=mini(arr);
        System.out.print(answer);
    }
}