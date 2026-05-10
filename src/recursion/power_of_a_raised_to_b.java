package recursion;
import java.util.Scanner;

public class power_of_a_raised_to_b {
    static int n;

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter base:");
        int a =sc.nextInt() ;
        System.out.print("Enter power:");
        int b =sc.nextInt() ;
        int result=pow(a,b);
        System.out.print( a + " raised to power "+  b  + " is " +  pow(a,b));


    }
     public static int pow(int a,int b){
        if(b==0)return 1;
        int ans=a*pow(a,b-1);
        return ans;

     }
}
