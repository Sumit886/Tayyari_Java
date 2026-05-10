package Arrays;
import java.util.Scanner;


public class Print_Only_Negative {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int arr[]=new int[5];
        int n=arr.length;
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();


        }
        for(int i=0;i<n;i++){
            if(arr[i]<0)System.out.print(arr[i]+" ");
        }

    }
}
