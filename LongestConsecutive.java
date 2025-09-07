import java.util.HashSet;
import java.util.Set;

public class LongestConsecutive {
   
    public int longestConsecutive(int[] nums) {
    //     if (nums.length == 0) return 0;
    //     Arrays.sort(nums);
    //     int longest=1;
    //     int cnt=0;
    //     int lastsmall=Integer.MIN_VALUE;
    //     for(int i=0;i<nums.length;i++){
    //         if(nums[i]-1==lastsmall){
    //             cnt++;
    //             lastsmall=nums[i];
    //         }
    //         else if(nums[i]!=lastsmall){
    //             cnt=1;
    //             lastsmall=nums[i];
    //         }
    //         longest=Math.max(longest, cnt);
    //     }
    // return longest;

    Set<Integer> set= new HashSet<>();
    if(nums.length==0) return 0;
    int longest=0;
    
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
    
        for(int num : set){
            if(!set.contains(num-1)){
                int cnt=1;
                int current=num;
                while(set.contains(current+1)){
                    current++;
                    cnt++;
                }
                longest=Math.max(longest,cnt);
            }
        }
        return longest;
    }
}

