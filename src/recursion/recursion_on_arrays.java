package recursion;
import java.util.Scanner;

public class recursion_on_arrays {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int[] arr={3,5,7,3,9,3,6,8,0};

        printarr(arr,0);
    }
    public static void printarr(int[] arr,int idx){
        if(idx==arr.length)return;
        System.out.print(arr[idx]+" ");
        printarr(arr,idx+1);


    }
}
