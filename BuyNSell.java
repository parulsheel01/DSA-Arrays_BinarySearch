

public class BuyNSell {
    public static int buynsell(int[] arr){
        int maxprofit=0;
        int buyVal=Integer.MAX_VALUE;
        //int mini=arr[0];
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]<buyVal){
                buyVal=arr[i];
            }
            else {
                int profit = arr[i]-buyVal;
                maxprofit=max(maxprofit, profit);
            }
        }

        // for(int i=1;i<arr.length;i++){
        //     int cost = arr[i]-mini;
        //     maxprofit=Math.max(maxprofit, cost);
        //     mini=Math.min(mini, arr[i]);
        // }
        
        return maxprofit;
    }

}
