public class MajorityEL2 {
    public static int majorityel(int[] arr){
        int cnt=0;
        int el=arr[0];
        for(int i=0;i<arr.length;i++){
            if(cnt==0){
                cnt=1;
                el=arr[i];
            }
            else if(arr[i]==el){
                cnt++;
            }
            else{
                cnt--;
            }
        }
        int cnt1=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==el){
                cnt1++;
            }
            if(cnt1>arr.length/2){
                return el;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int[] arr={7,7,5,7,1,5,7,5,5,7,7,1,1,1,1};

        int result = majorityel(arr);

        System.out.print(result);
    }
}
