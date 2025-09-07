class SplitArrayLargestSum {
    public static int numOfpainters(int[] nums, int time){
        int painter = 1;
        int timetaken = 0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(timetaken+nums[i]<=time){
                timetaken +=nums[i];
            }
            else{
                painter++;
                timetaken = nums[i];
            }
        }
        return painter; 
    }
    public int splitArray(int[] nums, int k) {
        int n = nums.length;
        int maxi = 0;
        int sum = 0;
        for(int i=0;i<n;i++){
            maxi = Math.max(maxi, nums[i]);
            sum = sum+nums[i];
        }
        int low = maxi;
        int high = sum;

        while(low<=high){
            if(k>n) return -1;
            int mid = (low+high)/2;
            if(numOfpainters(nums, mid)<=k){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return low;
    }
}