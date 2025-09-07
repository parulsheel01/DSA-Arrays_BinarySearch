
import java.util.ArrayList;
import java.util.List;

public class RearrangeArr2 {
    public static int[] rearrange(int[] arr){
        List<Integer> pos=new ArrayList<>();
        List<Integer> neg=new ArrayList<>();

        for(int i = 0;i<arr.length;i++){
            if(arr[i]>0){
                pos.add(arr[i]);
            }
            else{
                neg.add(arr[i]);
            }
        }

        if(pos.size()>neg.size()){
            for(int i = 0;i<neg.size();i++){
                arr[2*i]=pos.get(i);
                arr[2*i+1]=neg.get(i);
            }
            int ind=2*neg.size();
            for(int i=neg.size();i<pos.size();i++){
                arr[ind]=pos.get(i);
                ind++;
            }
        }
        else{
            for(int i=0;i<pos.size();i++){
                arr[2*1]=pos.get(i);
                arr[2*i+1]=neg.get(i);
            }
            int ind2=2*pos.size();
            for(int i=pos.size();i<neg.size();i++){
                arr[ind2]=neg.get(i);
                ind2++;
            }
        }
        return arr;
    }
    public static void main(String[] args){
        int[] arr={1,2,-4,-5,3,6};
        int[] result = rearrange(arr);

        for(int i = 0;i<arr.length;i++){
            System.out.print(result[i]+" ");
        }
    }
}
