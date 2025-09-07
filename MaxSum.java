public class MaxSum {
    public static int maxisum(int[] arr){
        int maxi=Integer.MIN_VALUE;
        int sum=0;
        int ansStart=0;
        int ansEnd=0;
        int start=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
           
            if(sum<0){
                sum=0;
                start=i+1;
            }
            if(sum>maxi){
                maxi=sum;
                ansStart=start;
                ansEnd=i;
            }
        }
        for(int i=ansStart;i<=ansEnd;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\n");
        System.out.println("maximum sum : " + maxi);
        return 0;
    }
    public static void main(String[] args){
        int[] arr={-2, -1, -3, 4, -1, 2, 1, -5, 4};
        
        int result = maxisum(arr);
    }
}
