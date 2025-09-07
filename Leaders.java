import java.util.ArrayList;
import java.util.List;

public class Leaders {
    public static List<Integer> leaders(int[] arr){
        List<Integer> ans=new ArrayList<>();
        int maxi=Integer.MIN_VALUE;
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]>maxi){
                maxi=arr[i];
                ans.add(maxi);
            }
        }
        //Collections.reverse(ans);
        return ans;
    }
    public static void main(String[] args){
        int[] arr={10,22,12,3,0,6};
        List<Integer> result=leaders(arr);
        for(int num:result){
            System.out.print(num+" ");
        }
    }
}
