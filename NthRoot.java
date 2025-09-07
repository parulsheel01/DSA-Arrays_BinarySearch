public class NthRoot {
    public static int func(int mid, int n, int m){
        long ans = 1;
        for(int i=1;i<=n;i++){
            ans=ans*mid;
            if(ans>m) return 2;
        }
        if(ans==m) return 1;
        return 0;
    }
    public static int nthroot(int m, int n){
        int low=1;
        int high=m;
        while(low<=high){
            int mid=(low+high)/2;
            int midN=func(mid,n,m);
            if(midN==1){
                return mid;
            }
            else if(midN==0) low=mid+1;
            else high=mid-1;
        }
        return -1;
    }
    public static void main(String[] args){
        System.out.println(nthroot(27, 3));  // Output: 3
        System.out.println(nthroot(16, 4));  // Output: 2
        System.out.println(nthroot(15, 2));  // Output: -1
    }
}
