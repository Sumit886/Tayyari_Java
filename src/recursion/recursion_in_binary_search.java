package recursion;
import java.util.Arrays;
import java.util.Scanner;

public class recursion_in_binary_search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = {2,4, 5,7,8, 9};
        int target = 9;
        int ans = search(nums, target);
        System.out.print("The target is found at index " + ans);
    }


    public static int helper(int[] nums,int target,int lo,int hi){
        if(lo>hi)return -1;
        int mid=(lo+hi)/2;
        if(nums[mid]==target)return mid;
        else if(nums[mid]>target)return helper(nums,target,lo,mid-1);
        else return helper(nums,target,mid+1,hi);
    }
    public static int search(int[] nums, int target) {
        int n=nums.length;
        return helper(nums,target,0,n-1);

    }
  }


