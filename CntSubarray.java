
import javax.swing.event.AncestorEvent;

public class CntSubarray {
    public static void main(String[] args){
        int cnt=1;
        List<Integer> ans=new ArrayList<>();
        for(int i=1;i<n;i++){
            
            if(arr[i]==arr[i-1]){
                cnt++;
            }
            else{
                cnt=1;
            }
            if(cnt>n/3){
                ans.add(arr[i]);
            }
            else{
                return -1;
            }
        }
        return ans;
        
    }
}
