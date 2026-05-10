package recursion;
import java.util.Scanner;

public class first_occurrence_in_an_array {
    public static int helper(int arr[], int tar, int lo, int hi) {

        if (lo > hi) return -1;
        int mid = (lo + hi) / 2;
        if (arr[mid] > tar) return helper(arr, tar, lo, mid - 1);
        else if (arr[mid] < tar) return helper(arr, tar, mid + 1, hi);
        else {

                if (mid == 0 || arr[mid-1] != tar)
                    return mid;
                else return helper(arr, tar, lo, mid - 1);
            }

        }


    public static int binarysearch(int arr[],int tar){
        int n =arr.length;
        int lo=0;
        int hi=n-1;
        return helper(arr,tar,0,n-1);

    }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int arr[] ={1,2,3,3,4,4,4,4,4,4,5,6,7};
        int tar=4;
        int ans =binarysearch(arr,tar);
        System.out.print("The first occurrence of " +  tar +  " element is at index "+ ans);
    }
}
