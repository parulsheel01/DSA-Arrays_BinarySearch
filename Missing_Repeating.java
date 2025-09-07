public class Missing_Repeating {
    public static int[] missing_repeating(int[] nums){
        
        int n=nums.length;
        long Sn=(n*(n+1))/2;
        long S2n=(n*(n+1)*(2*n+1))/6;
        long S=0;
        long S2=0;
        for(int i=0;i<n;i++){
            S=S+nums[i];
            S2+=(long)nums[i]*(long)nums[i];
        }
        long v1=S-Sn;
        long v2=S2-S2n;
        v2=v2/v1;
        long x=(v1+v2)/2;
        long y=x-v1;
        return new int[]{(int)x,(int)y};
        
    }
    public static void main(String[] args) {
        int[] arr={4,3,6,2,1,1};
        int[] res=missing_repeating(arr);

        System.out.print("Rep : "+res[0]+" Mis: "+res[1]);
        
    }
}
