
import java.util.Scanner;

public class Primenumber {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int num = sc.nextInt();
        
        int[] arr =new int[]{Integer.MAX_VALUE};
        for(int i=2;i<=num;i++){
            boolean prime = true;
            for(int j=2;j<=Math.sqrt(i);j++){
                if(i%j==0){
                    prime=false;
                    break;
                }
                else{
                    arr[j]=i;
                }
            }
        }
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }  
}
