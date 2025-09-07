public class Sqrt {
    public static int sqrt(int n){
        
        int ans=1;
        int low=1;
        int high=n;

        while(low<=high){
            int mid=(low+high)/2;
            
            if(mid*mid>n){
                high=mid-1;
            }
            else{
                ans=mid;
                low=mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args){
        int num=28;
        int result = sqrt(num);

        System.out.println(result);
    }
}
