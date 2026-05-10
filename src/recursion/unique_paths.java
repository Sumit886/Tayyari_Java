package recursion;
import java.util.Scanner;


public class unique_paths {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the number of rows:");
        int m =sc.nextInt();
        System.out.print("Enter the number of columns:");
        int n =sc.nextInt();
        int result=uniquepaths(m,n);
        System.out.print("The unique paths of  " + m + " and " + n + " are " + result);

    }
    public static int uniquepaths(int m,int n){
        if(m==1||n==1)return 1;
        int ans=uniquepaths(m-1,n)+uniquepaths(m,n-1);
        return ans;
    }
}
